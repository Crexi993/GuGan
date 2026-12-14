package com.gugan.client;

import com.gugan.GuGan;
import com.gugan.item.GunItem;
import com.gugan.network.ReloadPayload;
import com.gugan.network.ShootPayload;
import com.gugan.registry.ModDataComponents;
import com.gugan.registry.ModItems;
import com.gugan.registry.ModSounds;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.ComputeFovModifierEvent;
import net.neoforged.neoforge.client.event.InputEvent;
import net.neoforged.neoforge.client.event.RenderGuiEvent;
import net.neoforged.neoforge.client.event.RenderHandEvent;
import net.neoforged.neoforge.network.PacketDistributor;

/** Client-side game-bus listeners: R reload, LMB shooting, ADS pose. */
@EventBusSubscriber(modid = GuGan.MODID, bus = EventBusSubscriber.Bus.GAME, value = Dist.CLIENT)
public final class ClientEvents {
    private ClientEvents() {
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        GunHudOverlay.tickReload();
        Minecraft minecraft = Minecraft.getInstance();
        Player player = minecraft.player;
        while (ClientKeyMappings.RELOAD.consumeClick()) {
            PacketDistributor.sendToServer(new ReloadPayload());
            GunHudOverlay.startReload();
            playReloadSound(player);
        }
    }

    private static void playReloadSound(Player player) {
        if (player == null) {
            return;
        }
        ItemStack gunStack = player.getMainHandItem();
        if (!(gunStack.getItem() instanceof GunItem)) {
            gunStack = player.getOffhandItem();
        }
        if (!(gunStack.getItem() instanceof GunItem gun)) {
            return;
        }
        int current = gunStack.getOrDefault(ModDataComponents.AMMO.get(), 0);
        if (current >= gun.stats().ammoCapacity()) {
            return;
        }
        if (!player.isCreative() && countAmmo(player) <= 0) {
            return;
        }
        Minecraft.getInstance().getSoundManager().play(
                SimpleSoundInstance.forUI(ModSounds.M1911_RELOAD.get(), 1.0F, 1.0F));
    }

    private static int countAmmo(Player player) {
        int count = 0;
        for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
            ItemStack stack = player.getInventory().getItem(i);
            if (stack.is(ModItems.ACP_45.get())) {
                count += stack.getCount();
            }
        }
        return count;
    }

    @SubscribeEvent
    public static void onFov(ComputeFovModifierEvent event) {
        if (event.getPlayer().getMainHandItem().getItem() instanceof GunItem
                && event.getPlayer().isUsingItem()) {
            event.setNewFovModifier(event.getNewFovModifier() * 0.85F);
        }
    }

    @SubscribeEvent
    public static void onRenderHand(RenderHandEvent event) {
        if (event.getHand() != InteractionHand.MAIN_HAND
                || !(event.getItemStack().getItem() instanceof GunItem)) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null || !minecraft.player.isUsingItem()) {
            return;
        }
        // Raise the gun so its top sits at the crosshair line; keep it centred.
        event.getPoseStack().translate(-0.5F, 0.2345F, 0.0F);
    }

    @SubscribeEvent
    public static void onRenderGuiPre(RenderGuiEvent.Pre event) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null || minecraft.screen != null) {
            return;
        }
        if (minecraft.player.isUsingItem()
                && minecraft.player.getMainHandItem().getItem() instanceof GunItem) {
            // Clean ADS: hide hotbar, crosshair and other HUD elements.
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onMouseButton(InputEvent.MouseButton.Pre event) {
        if (event.getButton() != 0 || event.getAction() != 1) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null || minecraft.screen != null) {
            return;
        }
        if (!(minecraft.player.getMainHandItem().getItem() instanceof GunItem)) {
            return;
        }

        // Raw mouse input still works while right click is held for ADS.
        event.setCanceled(true);
        PacketDistributor.sendToServer(new ShootPayload());
        minecraft.player.swing(InteractionHand.MAIN_HAND);
    }
}
