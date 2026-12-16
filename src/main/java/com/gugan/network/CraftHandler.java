package com.gugan.network;

import com.gugan.menu.GunBenchMenu;
import com.gugan.menu.GunBenchRecipes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.handling.IPayloadContext;

/** Server-side validation and consumption for the gridless workbench. */
public final class CraftHandler {
    private CraftHandler() {
    }

    public static void handle(CraftRequestPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> craft(context.player(), payload.recipeId()));
    }

    private static void craft(Player player, String recipeId) {
        if (!(player.containerMenu instanceof GunBenchMenu)) {
            return;
        }
        GunBenchRecipes.Recipe recipe = GunBenchRecipes.byId(recipeId);
        if (recipe == null || !GunBenchRecipes.canCraft(player, recipe)) {
            return;
        }

        GunBenchRecipes.consume(player, recipe);
        ItemStack result = recipe.result().get();
        if (!player.getInventory().add(result)) {
            player.drop(result, false);
        }
        // The workbench screen reads the player's inventory directly. Force a
        // full slot sync so ingredient counts and the inventory view refresh
        // immediately after crafting, without closing the screen.
        player.getInventory().setChanged();
        player.inventoryMenu.broadcastChanges();
        player.containerMenu.broadcastChanges();
        player.level().playSound(null, player.getX(), player.getEyeY(), player.getZ(),
                SoundEvents.ITEM_PICKUP, SoundSource.PLAYERS, 0.5F, 1.4F);
    }
}
