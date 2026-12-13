package com.gugan.api;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.Event;

/** Fired after a GuGan gun is reloaded from the player's inventory. */
public class GunReloadEvent extends Event {
    private final Player player;
    private final ItemStack gun;
    private final int loaded;

    public GunReloadEvent(Player player, ItemStack gun, int loaded) {
        this.player = player;
        this.gun = gun;
        this.loaded = loaded;
    }

    public Player getPlayer() {
        return player;
    }

    public ItemStack getGun() {
        return gun;
    }

    public int getLoaded() {
        return loaded;
    }
}
