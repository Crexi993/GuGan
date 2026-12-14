package com.gugan.registry;

import com.gugan.GuGan;
import com.gugan.block.GunBenchBlock;
import com.gugan.block.GunBenchExtensionBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

/** Blocks used by the gun workbench. */
public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(GuGan.MODID);

    public static final DeferredBlock<GunBenchBlock> GUN_BENCH = BLOCKS.register("gun_workbench",
            () -> new GunBenchBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .strength(2.5F)
                    .sound(SoundType.WOOD)
                    .noOcclusion()));

    public static final DeferredBlock<GunBenchExtensionBlock> GUN_BENCH_EXTENSION =
            BLOCKS.register("gun_workbench_extension",
                    () -> new GunBenchExtensionBlock(BlockBehaviour.Properties.of()
                            .mapColor(MapColor.WOOD)
                            .strength(2.5F)
                            .sound(SoundType.WOOD)
                            .noOcclusion()));

    private ModBlocks() {
    }

    public static void register(IEventBus modEventBus) {
        BLOCKS.register(modEventBus);
    }
}
