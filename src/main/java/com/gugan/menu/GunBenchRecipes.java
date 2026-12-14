package com.gugan.menu;

import com.gugan.registry.ModItems;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

/** Hardcoded gridless workbench recipes for 0.0.3. */
public final class GunBenchRecipes {
    public record Ingredient(Supplier<? extends Item> item, int count) {
        public ItemStack stack() {
            return new ItemStack(item.get(), count);
        }

        public ItemStack icon() {
            return new ItemStack(item.get());
        }
    }

    public record Recipe(String id, String titleKey, List<Ingredient> ingredients,
                         Supplier<ItemStack> result) {
    }

    public static final List<Recipe> RECIPES = List.of(
            new Recipe("m1911", "gui.gugan.recipe.m1911",
                    List.of(
                            new Ingredient(() -> Items.IRON_INGOT, 4),
                            new Ingredient(() -> Items.IRON_BLOCK, 1),
                            new Ingredient(ModItems.IRON_GEAR, 2)
                    ),
                    () -> new ItemStack(ModItems.M1911.get())),
            new Recipe("casing", "gui.gugan.recipe.casing",
                    List.of(
                            new Ingredient(() -> Items.IRON_INGOT, 1),
                            new Ingredient(() -> Items.IRON_NUGGET, 1)
                    ),
                    () -> new ItemStack(ModItems.CASING.get(), 32)),
            new Recipe("acp_45", "gui.gugan.recipe.acp_45",
                    List.of(
                            new Ingredient(ModItems.CASING, 8),
                            new Ingredient(() -> Items.GUNPOWDER, 1)
                    ),
                    () -> new ItemStack(ModItems.ACP_45.get(), 8))
    );

    private GunBenchRecipes() {
    }

    public static Recipe byId(String id) {
        for (Recipe recipe : RECIPES) {
            if (recipe.id().equals(id)) {
                return recipe;
            }
        }
        return null;
    }

    public static int count(Player player, Ingredient ingredient) {
        int count = 0;
        Item item = ingredient.item().get();
        for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
            ItemStack stack = player.getInventory().getItem(i);
            if (stack.is(item)) {
                count += stack.getCount();
            }
        }
        return count;
    }

    public static boolean canCraft(Player player, Recipe recipe) {
        for (Ingredient ingredient : recipe.ingredients()) {
            if (count(player, ingredient) < ingredient.count()) {
                return false;
            }
        }
        return true;
    }

    public static void consume(Player player, Recipe recipe) {
        for (Ingredient ingredient : recipe.ingredients()) {
            int remaining = ingredient.count();
            Item item = ingredient.item().get();
            for (int i = 0; i < player.getInventory().getContainerSize() && remaining > 0; i++) {
                ItemStack stack = player.getInventory().getItem(i);
                if (!stack.is(item)) {
                    continue;
                }
                int taken = Math.min(remaining, stack.getCount());
                stack.shrink(taken);
                remaining -= taken;
            }
        }
        player.getInventory().setChanged();
    }
}
