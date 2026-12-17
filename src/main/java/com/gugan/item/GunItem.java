package com.gugan.item;

import com.gugan.entity.BulletEntity;
import com.gugan.registry.ModDataComponents;
import com.gugan.registry.ModItems;
import com.gugan.registry.ModSounds;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import java.util.List;
import java.util.Locale;
import java.util.function.Supplier;

/**
 * Firearm with an internal magazine.
 *
 * <p>Right click holds the aim (no shot). Left click fires through
 * {@link com.gugan.network.ShootHandler}. Aiming reduces the spread.</p>
 */
public class GunItem extends Item {
    private final GunStats stats;
    private final Supplier<? extends Item> ammoItem;
    private final Supplier<? extends Item> casingItem;
    private final Supplier<SoundEvent> shotSound;
    private final Supplier<SoundEvent> reloadSound;
    private final int reloadTicks;
    private final float adsX;
    private final float adsY;
    private final float adsPitch;
    private final float adsYaw;
    private final float adsRoll;

    /** Keeps the 0.0.3 constructor contract and M1911 defaults. */
    public GunItem(Properties properties, GunStats stats, Supplier<? extends Item> ammoItem) {
        this(properties, stats, ammoItem, ModItems.CASING, ModSounds.M1911_SHOT,
                ModSounds.M1911_RELOAD, 20, -0.5F, 0.2345F, 0.0F, 0.0F, 0.0F);
    }

    public GunItem(Properties properties, GunStats stats, Supplier<? extends Item> ammoItem,
                   Supplier<? extends Item> casingItem, Supplier<SoundEvent> shotSound,
                   Supplier<SoundEvent> reloadSound, int reloadTicks, float adsX, float adsY) {
        this(properties, stats, ammoItem, casingItem, shotSound, reloadSound, reloadTicks,
                adsX, adsY, 0.0F, 0.0F, 0.0F);
    }

    public GunItem(Properties properties, GunStats stats, Supplier<? extends Item> ammoItem,
                   Supplier<? extends Item> casingItem, Supplier<SoundEvent> shotSound,
                   Supplier<SoundEvent> reloadSound, int reloadTicks, float adsX, float adsY,
                   float adsPitch, float adsYaw, float adsRoll) {
        super(properties);
        this.stats = stats;
        this.ammoItem = ammoItem;
        this.casingItem = casingItem;
        this.shotSound = shotSound;
        this.reloadSound = reloadSound;
        this.reloadTicks = reloadTicks;
        this.adsX = adsX;
        this.adsY = adsY;
        this.adsPitch = adsPitch;
        this.adsYaw = adsYaw;
        this.adsRoll = adsRoll;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        int ammo = stack.getOrDefault(ModDataComponents.AMMO.get(), 0);

        if (!player.isCreative() && ammo <= 0) {
            if (!level.isClientSide) {
                player.displayClientMessage(Component.translatable("message.gugan.gun_empty"), true);
                level.playSound(null, player.getX(), player.getEyeY(), player.getZ(),
                        SoundEvents.ITEM_PICKUP, SoundSource.PLAYERS, 0.35F, 1.9F);
            }
            return InteractionResultHolder.fail(stack);
        }

        // Hold right click to aim. Left click fires via the shoot packet.
        // If a shield was being used in the other hand, release it before ADS.
        if (player.getOffhandItem().is(Items.SHIELD) && player.isUsingItem()) {
            player.stopUsingItem();
        }
        player.startUsingItem(hand);
        return InteractionResultHolder.consume(stack);
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return 72000;
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.NONE;
    }

    /** Spawns the bullet, muzzle flash and gunshot sound on the server. */
    public void fire(ServerLevel level, Player player, boolean aimed) {
        Vec3 start = player.getEyePosition();
        Vec3 direction = player.getViewVector(1.0F);
        Vec3 right = direction.cross(new Vec3(0.0D, 1.0D, 0.0D));
        if (right.lengthSqr() < 1.0E-6D) {
            right = new Vec3(1.0D, 0.0D, 0.0D);
        } else {
            right = right.normalize();
        }
        Vec3 muzzle = start.add(direction.scale(0.85D))
                .add(right.scale(aimed ? 0.10D : 0.28D))
                .add(0.0D, aimed ? -0.08D : -0.18D, 0.0D);
        double rayDistance = Math.max(16.0D, stats.range());
        HitResult viewHit = ProjectileUtil.getHitResultOnViewVector(player,
                entity -> entity != player && entity.isPickable() && !entity.isSpectator(), rayDistance);
        Vec3 aimPoint = viewHit.getType() == HitResult.Type.MISS
                ? start.add(direction.scale(rayDistance))
                : viewHit.getLocation();
        Vec3 shotDirection = aimPoint.subtract(muzzle).normalize();

        int maxLifeTicks = (int) Math.ceil(stats.range() / BulletEntity.SPEED) + 5;
        BulletEntity bullet = new BulletEntity(level, player, stats.damage(),
                stats.headshotMultiplier(), maxLifeTicks);
        bullet.setPos(muzzle.x, muzzle.y, muzzle.z);
        float spread = aimed ? stats.aimSpread() : stats.hipSpread();
        bullet.shoot(shotDirection.x, shotDirection.y, shotDirection.z, BulletEntity.SPEED, spread);
        level.addFreshEntity(bullet);

        // Small flash: do not block the center of the screen.
        level.sendParticles(ParticleTypes.SMOKE, muzzle.x, muzzle.y, muzzle.z,
                2, 0.02D, 0.02D, 0.02D, 0.005D);
        level.sendParticles(ParticleTypes.FLAME, muzzle.x, muzzle.y, muzzle.z,
                1, 0.008D, 0.008D, 0.008D, 0.0D);

        level.playSound(null, player.getX(), player.getEyeY(), player.getZ(),
                shotSound.get(), SoundSource.PLAYERS, 1.0F,
                aimed ? 1.02F : 0.98F);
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
                        Component.translatable(ammoItem.get().getDescriptionId() + ".caliber"))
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

    public Item casingItem() {
        return casingItem.get();
    }

    public SoundEvent shotSound() {
        return shotSound.get();
    }

    public SoundEvent reloadSound() {
        return reloadSound.get();
    }

    public int reloadTicks() {
        return reloadTicks;
    }

    public float adsX() {
        return adsX;
    }

    public float adsY() {
        return adsY;
    }

    public float adsPitch() {
        return adsPitch;
    }

    public float adsYaw() {
        return adsYaw;
    }

    public float adsRoll() {
        return adsRoll;
    }

    /** Semi-automatic by default; machine guns override this. */
    public boolean isAutomatic() {
        return false;
    }
}
