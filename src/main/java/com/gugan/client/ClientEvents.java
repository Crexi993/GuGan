package com.gugan.client;

import com.gugan.GuGan;
import com.gugan.item.GunItem;
import com.gugan.network.ReloadPayload;
import com.gugan.network.ShootPayload;
import com.gugan.registry.ModDataComponents;
import com.gugan.registry.ModItems;
import com.gugan.registry.ModSounds;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.ComputeFovModifierEvent;
import net.neoforged.neoforge.client.event.InputEvent;
import net.neoforged.neoforge.client.event.RenderGuiLayerEvent;
import net.neoforged.neoforge.client.event.RenderHandEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;
import net.neoforged.neoforge.network.PacketDistributor;
import org.lwjgl.glfw.GLFW;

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
            ItemStack gunStack = findGunStack(player);
            if (gunStack.getItem() instanceof GunItem gun) {
                GunHudOverlay.startReload(gun.reloadTicks());
                playReloadSound(player, gun, gunStack);
            }
        }
        // Automatic fire: keep sending shoot packets while LMB is held.
        if (player != null && minecraft.screen == null
                && GLFW.glfwGetMouseButton(minecraft.getWindow().getWindow(),
                GLFW.GLFW_MOUSE_BUTTON_LEFT) == GLFW.GLFW_PRESS
                && player.getMainHandItem().getItem() instanceof GunItem gun
                && gun.isAutomatic()) {
            PacketDistributor.sendToServer(new ShootPayload());
        }
    }

    private static ItemStack findGunStack(Player player) {
        if (player == null) {
            return ItemStack.EMPTY;
        }
        ItemStack gunStack = player.getMainHandItem();
        if (!(gunStack.getItem() instanceof GunItem)) {
            gunStack = player.getOffhandItem();
        }
        return gunStack;
    }

    private static void playReloadSound(Player player, GunItem gun, ItemStack gunStack) {
        if (player == null) {
            return;
        }
        int current = gunStack.getOrDefault(ModDataComponents.AMMO.get(), 0);
        if (current >= gun.stats().ammoCapacity()) {
            return;
        }
        if (!player.isCreative() && countAmmo(player, gun.ammoItem()) <= 0) {
            return;
        }
        Minecraft.getInstance().getSoundManager().play(
                SimpleSoundInstance.forUI(gun.reloadSound(), 1.0F, 1.0F));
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

    @SubscribeEvent
    public static void onFov(ComputeFovModifierEvent event) {
        if (event.getPlayer().getMainHandItem().getItem() instanceof GunItem
                && (event.getPlayer().isUsingItem() || AdsTuner.isEnabled())) {
            event.setNewFovModifier(event.getNewFovModifier() * 0.85F);
        }
    }

    @SubscribeEvent
    public static void onRenderHand(RenderHandEvent event) {
        Minecraft minecraft = Minecraft.getInstance();
        Player player = minecraft.player;
        if (player == null) {
            return;
        }
        if (event.getHand() == InteractionHand.OFF_HAND) {
            // BUG-003: while aiming a gun, hide a shield held in the other hand.
            if (player.isUsingItem()
                    && player.getMainHandItem().getItem() instanceof GunItem
                    && event.getItemStack().is(Items.SHIELD)) {
                event.setCanceled(true);
            }
            return;
        }
        if (event.getHand() != InteractionHand.MAIN_HAND
                || !(event.getItemStack().getItem() instanceof GunItem)
                || (!player.isUsingItem() && !AdsTuner.isEnabled())) {
            return;
        }
        // Raise the gun so its top sits at the crosshair line; keep it centred.
        GunItem gun = (GunItem) event.getItemStack().getItem();
        float adsX = gun.adsX();
        float adsY = gun.adsY();
        float adsPitch = gun.adsPitch();
        float adsYaw = gun.adsYaw();
        float adsRoll = gun.adsRoll();
        if (AdsTuner.isEnabled()) {
            AdsTuner.ensureGun(gun);
            adsX = AdsTuner.x();
            adsY = AdsTuner.y();
            adsPitch = AdsTuner.pitch();
            adsYaw = AdsTuner.yaw();
            adsRoll = AdsTuner.roll();
        }
        event.getPoseStack().translate(adsX, adsY, 0.0F);
        if (adsPitch != 0.0F) {
            event.getPoseStack().mulPose(Axis.XP.rotationDegrees(adsPitch));
        }
        if (adsYaw != 0.0F) {
            event.getPoseStack().mulPose(Axis.YP.rotationDegrees(adsYaw));
        }
        if (adsRoll != 0.0F) {
            event.getPoseStack().mulPose(Axis.ZP.rotationDegrees(adsRoll));
        }
    }

    @SubscribeEvent
    public static void onRenderGuiLayer(RenderGuiLayerEvent.Pre event) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null || minecraft.screen != null) {
            return;
        }
        // BUG-001: keep the ammo layer alive in ADS; hide only the hotbar,
        // crosshair and selected-item name that would overlap the sights.
        if (AdsTuner.isEnabled()) {
            // The tuning mode keeps the hotbar and crosshair visible.
            return;
        }
        if (!minecraft.player.isUsingItem()
                || !(minecraft.player.getMainHandItem().getItem() instanceof GunItem)) {
            return;
        }
        if (event.getName().equals(VanillaGuiLayers.HOTBAR)
                || event.getName().equals(VanillaGuiLayers.CROSSHAIR)
                || event.getName().equals(VanillaGuiLayers.SELECTED_ITEM_NAME)) {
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
