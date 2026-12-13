package com.gugan.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.neoforged.neoforge.client.settings.KeyConflictContext;
import org.lwjgl.glfw.GLFW;

/** Client key mappings. */
public final class ClientKeyMappings {
    public static final KeyMapping RELOAD = new KeyMapping(
            "key.gugan.reload",
            KeyConflictContext.IN_GAME,
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_R,
            "key.categories.gugan");

    private ClientKeyMappings() {
    }
}
