package com.gugan.api;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.Event;

/** Fired after a GuGan gun successfully shoots. */
public class GunFiredEvent extends Event {
    private final Player player;
    private final ItemStack gun;

    public GunFiredEvent(Player player, ItemStack gun) {
        this.player = player;
        this.gun = gun;
    }

    public Player getPlayer() {
        return player;
    }

    public ItemStack getGun() {
        return gun;
    }
}
