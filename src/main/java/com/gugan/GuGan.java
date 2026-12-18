package com.gugan;

import com.gugan.network.ModNetwork;
import com.gugan.registry.ModBlocks;
import com.gugan.registry.ModCreativeTabs;
import com.gugan.registry.ModDataComponents;
import com.gugan.registry.ModEntities;
import com.gugan.registry.ModItems;
import com.gugan.registry.ModMenus;
import com.gugan.registry.ModSounds;
import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

/**
 * Main entry point of the GuGan mod.
 *
 * <p>0.0.2: internal 7-round magazine, R reload, ammo HUD, faster bullets,
 * no durability and a public addon API.</p>
 */
@Mod(GuGan.MODID)
public final class GuGan {
    public static final String MODID = "gugan";
    public static final String VERSION = "0.0.4.3-ALPHA";
    public static final Logger LOGGER = LogUtils.getLogger();

    public GuGan(IEventBus modEventBus, ModContainer modContainer) {
        ModBlocks.register(modEventBus);
        ModItems.register(modEventBus);
        ModEntities.register(modEventBus);
        ModDataComponents.register(modEventBus);
        ModSounds.register(modEventBus);
        ModMenus.register(modEventBus);
        ModCreativeTabs.register(modEventBus);
        modEventBus.addListener(ModNetwork::register);
        LOGGER.info("[{}] version {} loaded", MODID, VERSION);
    }
}
