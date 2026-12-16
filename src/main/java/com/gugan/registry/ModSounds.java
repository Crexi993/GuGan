package com.gugan.registry;

import com.gugan.GuGan;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/** Custom GuGan sound events (files live under assets/gugan/sounds). */
public final class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS =
            DeferredRegister.create(Registries.SOUND_EVENT, GuGan.MODID);

    public static final DeferredHolder<SoundEvent, SoundEvent> M1911_SHOT =
            register("m1911_shot");
    public static final DeferredHolder<SoundEvent, SoundEvent> M1911_RELOAD =
            register("m1911_reload");
    public static final DeferredHolder<SoundEvent, SoundEvent> DEAGLE_SHOT =
            register("deagle_shot");
    public static final DeferredHolder<SoundEvent, SoundEvent> DEAGLE_RELOAD =
            register("deagle_reload");
    public static final DeferredHolder<SoundEvent, SoundEvent> MACHINE_GUN_SHOT =
            register("machine_gun_shot");
    public static final DeferredHolder<SoundEvent, SoundEvent> MACHINE_GUN_RELOAD =
            register("machine_gun_reload");

    private ModSounds() {
    }

    private static DeferredHolder<SoundEvent, SoundEvent> register(String name) {
        return SOUNDS.register(name, () -> SoundEvent.createVariableRangeEvent(
                ResourceLocation.fromNamespaceAndPath(GuGan.MODID, name)));
    }

    public static void register(IEventBus modEventBus) {
        SOUNDS.register(modEventBus);
    }
}
