package com.gugan.api;

import com.gugan.item.GunItem;
import com.gugan.registry.ModDataComponents;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;

/**
 * Public helpers for addons.
 *
 * <p>API version 1 is experimental until GuGan 1.0.0. Addons may compile
 * against the GuGan jar and use these helpers, item classes and events.</p>
 */
public final class GuGanAPI {
    public static final int API_VERSION = 1;

    private GuGanAPI() {
    }

    /** {@return true if the stack is a GuGan firearm} */
    public static boolean isGun(ItemStack stack) {
        return stack.getItem() instanceof GunItem;
    }

    /** {@return rounds currently loaded in the gun} */
    public static int getAmmo(ItemStack stack) {
        return stack.getOrDefault(ModDataComponents.AMMO.get(), 0);
    }

    /** Sets loaded rounds, clamped to the gun capacity. */
    public static void setAmmo(ItemStack stack, int ammo) {
        if (!(stack.getItem() instanceof GunItem gun)) {
            return;
        }
        stack.set(ModDataComponents.AMMO.get(), Mth.clamp(ammo, 0, gun.stats().ammoCapacity()));
    }

    /** {@return capacity of the gun, or 0 for a non-gun item} */
    public static int getCapacity(ItemStack stack) {
        return stack.getItem() instanceof GunItem gun ? gun.stats().ammoCapacity() : 0;
    }
}
