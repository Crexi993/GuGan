package com.gugan.network;

import com.gugan.GuGan;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

/** Client -> server request to reload the held gun. */
public record ReloadPayload() implements CustomPacketPayload {
    public static final Type<ReloadPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(GuGan.MODID, "reload"));

    public static final StreamCodec<RegistryFriendlyByteBuf, ReloadPayload> STREAM_CODEC =
            StreamCodec.unit(new ReloadPayload());

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
