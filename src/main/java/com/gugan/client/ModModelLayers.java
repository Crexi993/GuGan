package com.gugan.client;

import com.gugan.GuGan;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.ResourceLocation;

/** Client-side model layer ids. */
public final class ModModelLayers {
    public static final ModelLayerLocation BULLET = new ModelLayerLocation(
            ResourceLocation.fromNamespaceAndPath(GuGan.MODID, "bullet"), "main");

    private ModModelLayers() {
    }
}
