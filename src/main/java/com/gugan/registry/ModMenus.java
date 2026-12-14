package com.gugan.registry;

import com.gugan.GuGan;
import com.gugan.menu.GunBenchMenu;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/** Menu types. */
public final class ModMenus {
    public static final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(Registries.MENU, GuGan.MODID);

    public static final DeferredHolder<MenuType<?>, MenuType<GunBenchMenu>> GUN_BENCH =
            MENUS.register("gun_bench", () -> new MenuType<>(GunBenchMenu::new, FeatureFlags.VANILLA_SET));

    private ModMenus() {
    }

    public static void register(IEventBus modEventBus) {
        MENUS.register(modEventBus);
    }
}
