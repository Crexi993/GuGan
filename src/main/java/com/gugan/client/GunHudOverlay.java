package com.gugan.client;

import com.gugan.GuGan;
import com.gugan.item.GunItem;
import com.gugan.registry.ModDataComponents;
import com.gugan.registry.ModItems;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderGuiEvent;

/** Minimal ammo text just above the hotbar, TACZ style. */
@EventBusSubscriber(modid = GuGan.MODID, bus = EventBusSubscriber.Bus.GAME, value = Dist.CLIENT)
public final class GunHudOverlay {
    private static final int LEFT_MARGIN = 12;
    private static final int RIGHT_MARGIN = 12;
    private static final int BOTTOM_OFFSET = 46;
    private static final int AMMO_COLOR = 0xFFFFD166;
    private static final int RESERVE_COLOR = 0xFFB8C4D4;
    private static final int RELOAD_COLOR = 0xFFFF9F43;

    private static int reloadTicks;

    private GunHudOverlay() {
    }

    public static void startReload(int ticks) {
        reloadTicks = ticks;
    }

    public static void tickReload() {
        if (reloadTicks > 0) {
            reloadTicks--;
        }
    }

    @SubscribeEvent
    public static void onRenderGui(RenderGuiEvent.Post event) {
        Minecraft minecraft = Minecraft.getInstance();
        Player player = minecraft.player;
        if (player == null || minecraft.screen != null || minecraft.options.hideGui || player.isSpectator()) {
            return;
        }

        ItemStack main = player.getMainHandItem();
        ItemStack off = player.getOffhandItem();
        ItemStack gunStack;
        boolean rightSide;
        if (main.getItem() instanceof GunItem) {
            gunStack = main;
            rightSide = false;
        } else if (off.getItem() instanceof GunItem) {
            gunStack = off;
            rightSide = true;
        } else {
            return;
        }

        GunItem gun = (GunItem) gunStack.getItem();
        int current = gunStack.getOrDefault(ModDataComponents.AMMO.get(), 0);
        int capacity = gun.stats().ammoCapacity();
        int total = current + countAmmo(player, gun.ammoItem());

        Font font = minecraft.font;
        GuiGraphics graphics = event.getGuiGraphics();
        int screenHeight = minecraft.getWindow().getGuiScaledHeight();
        int baseX = rightSide
                ? minecraft.getWindow().getGuiScaledWidth() - RIGHT_MARGIN
                : LEFT_MARGIN;
        int y = screenHeight - BOTTOM_OFFSET;

        Component ammo = Component.translatable("hud.gugan.ammo", current, capacity);
        draw(graphics, font, ammo, baseX, y, AMMO_COLOR, rightSide);

        if (reloadTicks > 0) {
            Component reloading = Component.translatable("hud.gugan.reloading");
            draw(graphics, font, reloading, baseX, y + 11, RELOAD_COLOR, rightSide);
        } else {
            Component reserve = Component.translatable("hud.gugan.total", total);
            draw(graphics, font, reserve, baseX, y + 11, RESERVE_COLOR, rightSide);
        }
    }

    private static void draw(GuiGraphics graphics, Font font, Component text,
                             int baseX, int y, int color, boolean rightAlign) {
        int x = rightAlign ? baseX - font.width(text) : baseX;
        graphics.drawString(font, text, x, y, color, true);
    }

    private static int countAmmo(Player player, net.minecraft.world.item.Item ammoItem) {
        int count = 0;
        for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
            ItemStack stack = player.getInventory().getItem(i);
            if (stack.is(ammoItem)) {
                count += stack.getCount();
            }
        }
        return count;
    }
}
