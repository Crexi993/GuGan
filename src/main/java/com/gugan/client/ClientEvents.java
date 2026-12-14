package com.gugan.client;

import com.gugan.GuGan;
import com.gugan.item.GunItem;
import com.gugan.network.ReloadPayload;
import com.gugan.network.ShootPayload;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.ComputeFovModifierEvent;
import net.neoforged.neoforge.client.event.InputEvent;
import net.neoforged.neoforge.network.PacketDistributor;

/** Client-side game-bus listeners: R reload, LMB shooting. */
@EventBusSubscriber(modid = GuGan.MODID, bus = EventBusSubscriber.Bus.GAME, value = Dist.CLIENT)
public final class ClientEvents {
    private ClientEvents() {
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        GunHudOverlay.tickReload();
        while (ClientKeyMappings.RELOAD.consumeClick()) {
            PacketDistributor.sendToServer(new ReloadPayload());
            GunHudOverlay.startReload();
        }
    }

    @SubscribeEvent
    public static void onFov(ComputeFovModifierEvent event) {
        if (event.getPlayer().getMainHandItem().getItem() instanceof GunItem
                && event.getPlayer().isUsingItem()) {
            event.setNewFovModifier(event.getNewFovModifier() * 0.85F);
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
