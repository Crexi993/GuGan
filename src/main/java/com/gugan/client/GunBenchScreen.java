package com.gugan.client;

import com.gugan.GuGan;
import com.gugan.item.GunItem;
import com.gugan.menu.GunBenchMenu;
import com.gugan.menu.GunBenchRecipes;
import com.gugan.network.CraftRequestPayload;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.PacketDistributor;

/** Gridless workbench screen: cards, blueprint preview, ingredient bins. */
public class GunBenchScreen extends AbstractContainerScreen<GunBenchMenu> {
    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(GuGan.MODID, "textures/gui/gun_workbench.png");
    private static final int CARD_Y = 18;
    private static final int CARD_W = 84;
    private static final int CARD_H = 34;
    private static final int[] CARD_X = {20, 118, 216};
    private static final int[] BIN_X = {18, 68, 118, 168};

    private int selected;

    public GunBenchScreen(GunBenchMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        this.imageWidth = 320;
        this.imageHeight = 220;
        this.titleLabelY = -1000;
        this.inventoryLabelY = -1000;
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        graphics.blit(TEXTURE, leftPos, topPos, 0, 0, imageWidth, imageHeight, 320, 220);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        renderCards(graphics);
        renderPreview(graphics);
        renderStats(graphics);
        renderIngredients(graphics);
        renderCraftButton(graphics);
    }

    private void renderCards(GuiGraphics graphics) {
        for (int i = 0; i < GunBenchRecipes.RECIPES.size(); i++) {
            GunBenchRecipes.Recipe recipe = GunBenchRecipes.RECIPES.get(i);
            int x = leftPos + CARD_X[i];
            int y = topPos + CARD_Y;
            if (i == selected) {
                graphics.fill(x - 1, y - 1, x + CARD_W + 1, y + CARD_H + 1, 0xFFFFD166);
            }
            ItemStack icon = recipe.result().get();
            graphics.renderItem(icon, x + 6, y + 9);
            graphics.drawString(font, Component.translatable(recipe.titleKey()),
                    x + 27, y + 8, 0xFF20242B, false);
            graphics.drawString(font, Component.translatable("gui.gugan.recipe"),
                    x + 27, y + 19, 0xFF5B6675, false);
        }
    }

    private void renderPreview(GuiGraphics graphics) {
        ItemStack preview = selectedRecipe().result().get();
        graphics.pose().pushPose();
        graphics.pose().translate(leftPos + 115.0F, topPos + 118.0F, 120.0F);
        graphics.pose().scale(4.0F, 4.0F, 1.0F);
        graphics.renderItem(preview, -8, -8);
        graphics.pose().popPose();
    }

    private void renderStats(GuiGraphics graphics) {
        int x = leftPos + 236;
        int y = topPos + 74;
        ItemStack preview = selectedRecipe().result().get();
        if (preview.getItem() instanceof GunItem gun) {
            graphics.drawString(font, "DMG " + gun.stats().damage(), x, y, 0xFFFFD166, false);
            graphics.drawString(font, "MAG " + gun.stats().ammoCapacity(), x, y + 9, 0xFFB8C4D4, false);
            graphics.drawString(font, "HIP " + gun.stats().hipSpread(), x, y + 18, 0xFFB8C4D4, false);
            graphics.drawString(font, "AIM " + gun.stats().aimSpread(), x, y + 27, 0xFFB8C4D4, false);
        } else {
            graphics.drawString(font, preview.getHoverName(), x, y, 0xFFB8C4D4, false);
        }
    }

    private void renderIngredients(GuiGraphics graphics) {
        GunBenchRecipes.Recipe recipe = selectedRecipe();
        for (int i = 0; i < recipe.ingredients().size() && i < BIN_X.length; i++) {
            GunBenchRecipes.Ingredient ingredient = recipe.ingredients().get(i);
            int have = GunBenchRecipes.count(menu.player(), ingredient);
            int x = leftPos + BIN_X[i];
            int y = topPos + 178;
            graphics.renderItem(ingredient.icon(), x + 4, y + 4);
            int color = have >= ingredient.count() ? 0xFF9FE08A : 0xFFFF8A80;
            graphics.drawString(font, have + "/" + ingredient.count(), x + 22, y + 7, color, false);
        }
    }

    private void renderCraftButton(GuiGraphics graphics) {
        boolean ready = GunBenchRecipes.canCraft(menu.player(), selectedRecipe());
        int color = ready ? 0xFFFFD166 : 0xFF6D7685;
        graphics.drawCenteredString(font, Component.translatable("gui.gugan.craft"),
                leftPos + 269, topPos + 190, color);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        double mx = mouseX - leftPos;
        double my = mouseY - topPos;
        for (int i = 0; i < GunBenchRecipes.RECIPES.size(); i++) {
            if (mx >= CARD_X[i] && mx <= CARD_X[i] + CARD_W
                    && my >= CARD_Y && my <= CARD_Y + CARD_H) {
                selected = i;
                return true;
            }
        }
        if (mx >= 230 && mx <= 308 && my >= 120 && my <= 208) {
            GunBenchRecipes.Recipe recipe = selectedRecipe();
            if (GunBenchRecipes.canCraft(menu.player(), recipe)) {
                PacketDistributor.sendToServer(new CraftRequestPayload(recipe.id()));
            }
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    private GunBenchRecipes.Recipe selectedRecipe() {
        return GunBenchRecipes.RECIPES.get(Math.max(0, Math.min(selected,
                GunBenchRecipes.RECIPES.size() - 1)));
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
