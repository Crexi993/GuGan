package com.gugan.menu;

import com.gugan.registry.ModMenus;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;

/** Menu for the gridless gun workbench. Crafting is handled by packets. */
public class GunBenchMenu extends AbstractContainerMenu {
    private final Player player;

    public GunBenchMenu(int id, Inventory inventory) {
        super(ModMenus.GUN_BENCH.get(), id);
        this.player = inventory.player;
    }

    public Player player() {
        return player;
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean stillValid(Player player) {
        return true;
    }
}
