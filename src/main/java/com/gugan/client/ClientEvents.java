package com.gugan.client;

import com.gugan.GuGan;
import com.gugan.network.ReloadPayload;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;

/** Client-side game-bus listeners. */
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
}
