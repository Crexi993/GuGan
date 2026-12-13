package com.gugan.item;

import com.gugan.api.GunFiredEvent;
import com.gugan.entity.BulletEntity;
import com.gugan.registry.ModDataComponents;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.NeoForge;

import java.util.List;
import java.util.Locale;
import java.util.function.Supplier;

/**
 * Firearm with an internal magazine.
 *
 * <p>The gun stores {@code gugan:ammo} rounds. Shooting consumes one round from
 * the gun; pressing R (handled by {@link com.gugan.network.ReloadHandler})
 * loads rounds from the player's inventory. There is no durability.</p>
 */
public class GunItem extends Item {
    private final GunStats stats;
    private final Supplier<? extends Item> ammoItem;

    public GunItem(Properties properties, GunStats stats, Supplier<? extends Item> ammoItem) {
        super(properties);
        this.stats = stats;
        this.ammoItem = ammoItem;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (player.getCooldowns().isOnCooldown(this)) {
            return InteractionResultHolder.fail(stack);
        }

        int ammo = stack.getOrDefault(ModDataComponents.AMMO.get(), 0);
        if (!player.isCreative() && ammo <= 0) {
            if (!level.isClientSide) {
                player.displayClientMessage(Component.translatable("message.gugan.gun_empty"), true);
                level.playSound(null, player.getX(), player.getEyeY(), player.getZ(),
                        SoundEvents.ITEM_PICKUP, SoundSource.PLAYERS, 0.4F, 1.9F);
            }
            return InteractionResultHolder.fail(stack);
        }

        if (level instanceof ServerLevel serverLevel) {
            fire(serverLevel, player);
            if (!player.isCreative()) {
                stack.set(ModDataComponents.AMMO.get(), Math.max(0, ammo - 1));
            }
            player.getCooldowns().addCooldown(this, stats.cooldownTicks());
            NeoForge.EVENT_BUS.post(new GunFiredEvent(player, stack));
        }

        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }

    /** Spawns the bullet, muzzle flash and gunshot sound on the server. */
    protected void fire(ServerLevel level, Player player) {
        Vec3 start = player.getEyePosition();
        Vec3 direction = player.getViewVector(1.0F);
        Vec3 muzzle = start.add(direction.scale(0.6D));

        int maxLifeTicks = (int) Math.ceil(stats.range() / BulletEntity.SPEED) + 5;
        BulletEntity bullet = new BulletEntity(level, player, stats.damage(),
                stats.headshotMultiplier(), maxLifeTicks);
        bullet.setPos(muzzle.x, muzzle.y, muzzle.z);
        bullet.shoot(direction.x, direction.y, direction.z, BulletEntity.SPEED, 0.0F);
        level.addFreshEntity(bullet);

        level.sendParticles(ParticleTypes.SMOKE, muzzle.x, muzzle.y, muzzle.z,
                4, 0.03D, 0.03D, 0.03D, 0.01D);
        level.sendParticles(ParticleTypes.FLAME, muzzle.x, muzzle.y, muzzle.z,
                2, 0.02D, 0.02D, 0.02D, 0.0D);

        level.playSound(null, player.getX(), player.getEyeY(), player.getZ(),
                SoundEvents.CROSSBOW_SHOOT, SoundSource.PLAYERS, 1.2F, 1.35F);
    }

    @Override
    public void inventoryTick(ItemStack stack, Level level, Entity entity, int slotId, boolean isSelected) {
        // Migrate 0.0.1 guns: remove the old durability components.
        if (stack.get(DataComponents.MAX_DAMAGE) != null) {
            stack.remove(DataComponents.MAX_DAMAGE);
        }
        if (stack.get(DataComponents.DAMAGE) != null) {
            stack.remove(DataComponents.DAMAGE);
        }
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context,
                                List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        int ammo = stack.getOrDefault(ModDataComponents.AMMO.get(), 0);
        tooltipComponents.add(Component.translatable("tooltip.gugan.gun.loaded",
                        ammo, stats.ammoCapacity())
                .withStyle(ChatFormatting.GRAY));
        tooltipComponents.add(Component.translatable("tooltip.gugan.gun.ammo",
                        Component.translatable(ammoItem.get().getDescriptionId()))
                .withStyle(ChatFormatting.DARK_GRAY));
        tooltipComponents.add(Component.translatable("tooltip.gugan.gun.damage",
                        Component.literal(String.format(Locale.ROOT, "%.1f", stats.damage())))
                .withStyle(ChatFormatting.DARK_GRAY));
    }

    public GunStats stats() {
        return stats;
    }

    public Item ammoItem() {
        return ammoItem.get();
    }
}
