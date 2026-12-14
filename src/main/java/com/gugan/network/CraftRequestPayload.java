package com.gugan.network;

import com.gugan.GuGan;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

/** Client -> server request to craft one workbench recipe. */
public record CraftRequestPayload(String recipeId) implements CustomPacketPayload {
    public static final Type<CraftRequestPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(GuGan.MODID, "gun_bench_craft"));

    public static final StreamCodec<RegistryFriendlyByteBuf, CraftRequestPayload> STREAM_CODEC =
            StreamCodec.composite(ByteBufCodecs.STRING_UTF8, CraftRequestPayload::recipeId,
                    CraftRequestPayload::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
