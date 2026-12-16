package com.gugan.event;

import com.gugan.GuGan;
import com.gugan.item.GunItem;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingShieldBlockEvent;

/** Common gameplay safeguards for aiming a firearm. */
@EventBusSubscriber(modid = GuGan.MODID, bus = EventBusSubscriber.Bus.GAME)
public final class GuGanEvents {
    private GuGanEvents() {
    }

    @SubscribeEvent
    public static void onShieldBlock(LivingShieldBlockEvent event) {
        if (event.getEntity() instanceof Player player
                && player.isUsingItem()
                && player.getMainHandItem().getItem() instanceof GunItem) {
            // BUG-003: a shield in the other hand must not block damage while
            // the player is aiming/firing a gun.
            event.setBlocked(false);
            event.setBlockedDamage(0.0F);
        }
    }
}
