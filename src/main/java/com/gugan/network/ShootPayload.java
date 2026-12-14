package com.gugan.network;

import com.gugan.GuGan;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

/** Client -> server request to fire the held gun. */
public record ShootPayload() implements CustomPacketPayload {
    public static final Type<ShootPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(GuGan.MODID, "shoot"));

    public static final StreamCodec<RegistryFriendlyByteBuf, ShootPayload> STREAM_CODEC =
            StreamCodec.unit(new ShootPayload());

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
