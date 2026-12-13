package com.gugan.network;

import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

/** Network registration for GuGan. */
public final class ModNetwork {
    private ModNetwork() {
    }

    public static void register(RegisterPayloadHandlersEvent event) {
        event.registrar("1").playToServer(
                ReloadPayload.TYPE,
                ReloadPayload.STREAM_CODEC,
                ReloadHandler::handle);
    }
}
