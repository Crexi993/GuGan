package com.gugan.network;

import com.gugan.api.GunFiredEvent;
import com.gugan.item.GunItem;
import com.gugan.registry.ModDataComponents;
import com.gugan.registry.ModItems;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.network.handling.IPayloadContext;

/** Server-side firing, spread, magazine and casing recovery. */
public final class ShootHandler {
    /** 90% of cases are recovered; 10% break. */
    public static final float CASING_RECOVERY_CHANCE = 0.90F;

    private ShootHandler() {
    }

    public static void handle(ShootPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> shoot(context.player()));
    }

    private static void shoot(Player player) {
        ItemStack stack = player.getMainHandItem();
        if (!(stack.getItem() instanceof GunItem gun)) {
            return;
        }
        if (player.getCooldowns().isOnCooldown(gun)) {
            return;
        }

        int ammo = stack.getOrDefault(ModDataComponents.AMMO.get(), 0);
        if (!player.isCreative() && ammo <= 0) {
            player.displayClientMessage(Component.translatable("message.gugan.gun_empty"), true);
            player.level().playSound(null, player.getX(), player.getEyeY(), player.getZ(),
                    SoundEvents.ITEM_PICKUP, SoundSource.PLAYERS, 0.35F, 1.9F);
            // Avoid chat spam while an automatic trigger is held on an empty gun.
            player.getCooldowns().addCooldown(gun, 4);
            return;
        }

        if (!(player.level() instanceof ServerLevel serverLevel)) {
            return;
        }

        boolean aimed = player.isUsingItem();
        gun.fire(serverLevel, player, aimed);

        if (!player.isCreative()) {
            stack.set(ModDataComponents.AMMO.get(), Math.max(0, ammo - 1));
            if (player.getRandom().nextFloat() < CASING_RECOVERY_CHANCE) {
                ItemStack casing = new ItemStack(gun.casingItem());
                if (!player.getInventory().add(casing)) {
                    player.drop(casing, false);
                }
            }
        }

        player.getCooldowns().addCooldown(gun, gun.stats().cooldownTicks());
        NeoForge.EVENT_BUS.post(new GunFiredEvent(player, stack));
    }
}
