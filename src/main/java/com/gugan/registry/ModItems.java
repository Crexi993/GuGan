package com.gugan.registry;

import com.gugan.GuGan;
import com.gugan.item.DesertEagleItem;
import com.gugan.item.MachineGunItem;
import com.gugan.item.M1911Item;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

/** All items added by the mod. */
public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(GuGan.MODID);

    /** Crafting component: an iron gear. */
    public static final DeferredItem<Item> IRON_GEAR =
            ITEMS.registerSimpleItem("iron_gear", new Item.Properties());

    /** Ammunition: one .45 ACP cartridge. */
    public static final DeferredItem<Item> ACP_45 =
            ITEMS.registerSimpleItem("acp_45", new Item.Properties().stacksTo(64));

    /** Empty .45 ACP casing, recovered after shooting. */
    public static final DeferredItem<Item> CASING =
            ITEMS.registerSimpleItem("casing", new Item.Properties().stacksTo(64));

    /** Ammunition and casings for the 0.0.4 calibers. */
    public static final DeferredItem<Item> AMMO_50AE =
            ITEMS.registerSimpleItem("ammo_50ae", new Item.Properties().stacksTo(64));
    public static final DeferredItem<Item> CASING_50AE =
            ITEMS.registerSimpleItem("casing_50ae", new Item.Properties().stacksTo(64));
    public static final DeferredItem<Item> AMMO_762X54 =
            ITEMS.registerSimpleItem("ammo_762x54", new Item.Properties().stacksTo(64));
    public static final DeferredItem<Item> CASING_762X54 =
            ITEMS.registerSimpleItem("casing_762x54", new Item.Properties().stacksTo(64));

    /** Crafting component for the PKM. */
    public static final DeferredItem<Item> BELT_FEED =
            ITEMS.registerSimpleItem("belt_feed", new Item.Properties());

    /** The 2-block gun workbench item. */
    public static final DeferredItem<BlockItem> GUN_BENCH =
            ITEMS.register("gun_workbench", () -> new BlockItem(
                    ModBlocks.GUN_BENCH.get(), new Item.Properties()));

    /** The M1911 pistol: no durability, 7-round internal magazine. */
    public static final DeferredItem<M1911Item> M1911 =
            ITEMS.registerItem("m1911",
                    properties -> new M1911Item(properties, ModItems.ACP_45),
                    new Item.Properties().stacksTo(1));

    /** Desert Eagle: 0.50 AE, 7-round semi-automatic. */
    public static final DeferredItem<DesertEagleItem> DESERT_EAGLE =
            ITEMS.registerItem("desert_eagle",
                    DesertEagleItem::new,
                    new Item.Properties().stacksTo(1));

    /** PKM: 7.62x54mmR, 40-round automatic machine gun. */
    public static final DeferredItem<MachineGunItem> MACHINE_GUN =
            ITEMS.registerItem("machine_gun",
                    MachineGunItem::new,
                    new Item.Properties().stacksTo(1));

    private ModItems() {
    }

    public static void register(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
    }
}
