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
    private static final int PAGE_SIZE = 3;
    private static final int[] CARD_X = {20, 118, 216};
    private static final int[] BIN_X = {16, 56, 96, 136, 176};

    private int selected;
    private int page;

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
        renderPager(graphics);
        renderPreview(graphics);
        renderStats(graphics);
        renderIngredients(graphics);
        renderCraftButton(graphics);
    }

    private void renderCards(GuiGraphics graphics) {
        for (int i = 0; i < PAGE_SIZE; i++) {
            int index = page * PAGE_SIZE + i;
            if (index >= GunBenchRecipes.RECIPES.size()) {
                break;
            }
            GunBenchRecipes.Recipe recipe = GunBenchRecipes.RECIPES.get(index);
            int x = leftPos + CARD_X[i];
            int y = topPos + CARD_Y;
            if (index == selected) {
                graphics.fill(x - 1, y - 1, x + CARD_W + 1, y + CARD_H + 1, 0xFFFFD166);
            }
            ItemStack icon = recipe.result().get();
            graphics.renderItem(icon, x + 11, y + 9);
            // Fit long recipe names inside the free space after the icon.
            drawFitted(graphics, Component.translatable(recipe.titleKey()),
                    x + 34, y + 13, 0xFF20242B, CARD_W - 38);
        }
    }

    private void renderPager(GuiGraphics graphics) {
        int pages = (GunBenchRecipes.RECIPES.size() + PAGE_SIZE - 1) / PAGE_SIZE;
        if (page > 0) {
            graphics.drawString(font, Component.literal("<"), leftPos + 7, topPos + 5, 0xFFFFD166, false);
        }
        if (page + 1 < pages) {
            graphics.drawString(font, Component.literal(">"), leftPos + imageWidth - 14, topPos + 5, 0xFFFFD166, false);
        }
        graphics.drawCenteredString(font, Component.literal((page + 1) + "/" + pages),
                leftPos + imageWidth / 2, topPos + 5, 0xFFB8C4D4);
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
            drawWrappedName(graphics, preview.getHoverName(), x, y, 0xFFB8C4D4, imageWidth - 236 - 8);
        }
    }

    private void renderIngredients(GuiGraphics graphics) {
        GunBenchRecipes.Recipe recipe = selectedRecipe();
        for (int i = 0; i < recipe.ingredients().size() && i < BIN_X.length; i++) {
            GunBenchRecipes.Ingredient ingredient = recipe.ingredients().get(i);
            int have = GunBenchRecipes.count(menu.player(), ingredient);
            int x = leftPos + BIN_X[i];
            int y = topPos + 178;
            graphics.renderItem(ingredient.icon(), x + 3, y + 4);
            int color = have >= ingredient.count() ? 0xFF9FE08A : 0xFFFF8A80;
            graphics.drawString(font, have + "/" + ingredient.count(), x + 20, y + 7, color, false);
        }
    }

    private void renderCraftButton(GuiGraphics graphics) {
        boolean ready = GunBenchRecipes.canCraft(menu.player(), selectedRecipe());
        int color = ready ? 0xFFFFD166 : 0xFF6D7685;
        graphics.drawCenteredString(font, Component.translatable("gui.gugan.craft"),
                leftPos + 269, topPos + 190, color);
    }

    /** Draws one line, shrinking it only when it is wider than the available space. */
    private void drawFitted(GuiGraphics graphics, Component text, int x, int y, int color, int maxWidth) {
        int width = font.width(text);
        float scale = width > maxWidth && width > 0 ? (float) maxWidth / width : 1.0F;
        graphics.pose().pushPose();
        graphics.pose().translate(x, y, 0.0F);
        graphics.pose().scale(scale, scale, 1.0F);
        graphics.drawString(font, text, 0, 0, color, false);
        graphics.pose().popPose();
    }

    /** Splits an item name into two lines when it would overflow the right panel. */
    private void drawWrappedName(GuiGraphics graphics, Component text, int x, int y, int color, int maxWidth) {
        String[] words = text.getString().split(" ");
        String first = "";
        String second = "";
        for (String word : words) {
            String candidate = first.isEmpty() ? word : first + " " + word;
            if (font.width(candidate) <= maxWidth || first.isEmpty()) {
                first = candidate;
            } else {
                second = second.isEmpty() ? word : second + " " + word;
            }
        }
        drawFitted(graphics, Component.literal(first), x, y, color, maxWidth);
        if (!second.isEmpty()) {
            drawFitted(graphics, Component.literal(second), x, y + 9, color, maxWidth);
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        double mx = mouseX - leftPos;
        double my = mouseY - topPos;
        int pages = (GunBenchRecipes.RECIPES.size() + PAGE_SIZE - 1) / PAGE_SIZE;
        if (my >= 2 && my <= 18) {
            if (mx >= 4 && mx <= 22 && page > 0) {
                page--;
                selected = page * PAGE_SIZE;
                return true;
            }
            if (mx >= imageWidth - 24 && mx <= imageWidth - 4 && page + 1 < pages) {
                page++;
                selected = page * PAGE_SIZE;
                return true;
            }
        }
        for (int i = 0; i < PAGE_SIZE; i++) {
            int index = page * PAGE_SIZE + i;
            if (index >= GunBenchRecipes.RECIPES.size()) {
                break;
            }
            if (mx >= CARD_X[i] && mx <= CARD_X[i] + CARD_W
                    && my >= CARD_Y && my <= CARD_Y + CARD_H) {
                selected = index;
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
