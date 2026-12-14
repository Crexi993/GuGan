package com.gugan.network;

import com.gugan.api.GunReloadEvent;
import com.gugan.item.GunItem;
import com.gugan.registry.ModDataComponents;
import com.gugan.registry.ModItems;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.network.handling.IPayloadContext;

/** Server-side reload logic. */
public final class ReloadHandler {
    public static final int RELOAD_TICKS = 20;

    private ReloadHandler() {
    }

    public static void handle(ReloadPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> reload(context.player()));
    }

    private static void reload(Player player) {
        ItemStack main = player.getMainHandItem();
        ItemStack off = player.getOffhandItem();
        ItemStack gunStack = main.getItem() instanceof GunItem ? main
                : off.getItem() instanceof GunItem ? off : ItemStack.EMPTY;
        if (gunStack.isEmpty()) {
            return;
        }

        GunItem gun = (GunItem) gunStack.getItem();
        if (player.getCooldowns().isOnCooldown(gun)) {
            return;
        }

        int capacity = gun.stats().ammoCapacity();
        int current = gunStack.getOrDefault(ModDataComponents.AMMO.get(), 0);
        if (current >= capacity) {
            player.displayClientMessage(Component.translatable("message.gugan.magazine_full"), true);
            return;
        }

        int available = countAmmo(player);
        int toLoad = player.isCreative()
                ? capacity - current
                : Math.min(capacity - current, available);

        if (toLoad <= 0) {
            player.displayClientMessage(Component.translatable("message.gugan.no_ammo"), true);
            player.level().playSound(null, player.getX(), player.getEyeY(), player.getZ(),
                    SoundEvents.ITEM_PICKUP, SoundSource.PLAYERS, 0.4F, 1.8F);
            return;
        }

        if (!player.isCreative()) {
            consumeAmmo(player, toLoad);
        }
        gunStack.set(ModDataComponents.AMMO.get(), current + toLoad);
        player.getCooldowns().addCooldown(gun, RELOAD_TICKS);

        player.displayClientMessage(Component.translatable("message.gugan.reloaded", toLoad), true);
        player.level().playSound(null, player.getX(), player.getEyeY(), player.getZ(),
                com.gugan.registry.ModSounds.M1911_RELOAD.get(), SoundSource.PLAYERS, 1.0F, 1.0F);
        NeoForge.EVENT_BUS.post(new GunReloadEvent(player, gunStack, toLoad));
    }

    private static int countAmmo(Player player) {
        Inventory inventory = player.getInventory();
        int count = 0;
        for (int i = 0; i < inventory.getContainerSize(); i++) {
            ItemStack stack = inventory.getItem(i);
            if (stack.is(ModItems.ACP_45.get())) {
                count += stack.getCount();
            }
        }
        return count;
    }

    private static void consumeAmmo(Player player, int amount) {
        Inventory inventory = player.getInventory();
        int remaining = amount;
        for (int i = 0; i < inventory.getContainerSize() && remaining > 0; i++) {
            ItemStack stack = inventory.getItem(i);
            if (!stack.is(ModItems.ACP_45.get())) {
                continue;
            }
            int taken = Math.min(remaining, stack.getCount());
            stack.shrink(taken);
            remaining -= taken;
        }
        inventory.setChanged();
    }
}
