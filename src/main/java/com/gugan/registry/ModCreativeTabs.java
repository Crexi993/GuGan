package com.gugan.registry;

import com.gugan.GuGan;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

/** The GuGan creative tab. */
public final class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, GuGan.MODID);

    public static final Supplier<CreativeModeTab> GUGAN_TAB = TABS.register("gugan",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.gugan"))
                    .icon(() -> new ItemStack(ModItems.M1911.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.M1911.get());
                        output.accept(ModItems.DESERT_EAGLE.get());
                        output.accept(ModItems.MACHINE_GUN.get());
                        output.accept(ModItems.ACP_45.get());
                        output.accept(ModItems.CASING.get());
                        output.accept(ModItems.AMMO_50AE.get());
                        output.accept(ModItems.CASING_50AE.get());
                        output.accept(ModItems.AMMO_762X54.get());
                        output.accept(ModItems.CASING_762X54.get());
                        output.accept(ModItems.BELT_FEED.get());
                        output.accept(ModItems.IRON_GEAR.get());
                        output.accept(ModItems.GUN_BENCH.get());
                    })
                    .build());

    private ModCreativeTabs() {
    }

    public static void register(IEventBus modEventBus) {
        TABS.register(modEventBus);
    }
}
