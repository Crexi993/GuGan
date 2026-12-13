package com.gugan.entity;

import com.gugan.registry.ModEntities;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.NeoForge;

/**
 * The .45 ACP bullet fired by the M1911.
 *
 * <p>This entity is not an item and cannot be obtained. It moves every tick,
 * checks the swept path for blocks and entities, applies damage with an
 * optional headshot multiplier, leaves a short particle trail and discards
 * itself on impact or after its maximum lifetime.</p>
 */
public class BulletEntity extends Projectile {
    /** Blocks per tick. 6.0 = 120 blocks per second. */
    public static final float SPEED = 6.0F;

    private float damage = 7.0F;
    private float headshotMultiplier = 1.5F;
    private int maxLifeTicks = 25;

    public BulletEntity(EntityType<? extends BulletEntity> entityType, Level level) {
        super(entityType, level);
    }

    public BulletEntity(Level level, Player owner, float damage, float headshotMultiplier, int maxLifeTicks) {
        this(ModEntities.BULLET.get(), level);
        this.setOwner(owner);
        this.damage = damage;
        this.headshotMultiplier = headshotMultiplier;
        this.maxLifeTicks = maxLifeTicks;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        // No synced data: position, rotation and velocity are enough on the client.
    }

    @Override
    public void tick() {
        super.tick();

        if (this.tickCount > this.maxLifeTicks) {
            this.discard();
            return;
        }

        HitResult hitResult = ProjectileUtil.getHitResultOnMoveVector(this, this::canHitEntity);
        if (hitResult.getType() != HitResult.Type.MISS) {
            if (!this.level().isClientSide) {
                this.onHit(hitResult);
            }
            this.discard();
            return;
        }

        Vec3 movement = this.getDeltaMovement();
        this.setPos(this.getX() + movement.x, this.getY() + movement.y, this.getZ() + movement.z);
        this.updateRotation(movement);

        if (this.level() instanceof ServerLevel serverLevel && this.tickCount % 2 == 0) {
            serverLevel.sendParticles(ParticleTypes.END_ROD,
                    this.getX(), this.getY(), this.getZ(), 1, 0.0D, 0.0D, 0.0D, 0.0D);
        }
    }

    private void updateRotation(Vec3 movement) {
        if (movement.lengthSqr() > 1.0E-7D) {
            double horizontal = movement.horizontalDistance();
            this.setYRot((float) (Mth.atan2(movement.x, movement.z) * 180.0D / Math.PI));
            this.setXRot((float) (Mth.atan2(movement.y, horizontal) * 180.0D / Math.PI));
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);
        if (!(this.level() instanceof ServerLevel serverLevel)) {
            return;
        }

        Entity target = result.getEntity();
        Entity owner = this.getOwner();
        DamageSource source = owner instanceof Player player
                ? serverLevel.damageSources().playerAttack(player)
                : serverLevel.damageSources().generic();

        float finalDamage = this.damage;
        if (target instanceof LivingEntity living
                && result.getLocation().y >= living.getY() + living.getBbHeight() * 0.8D) {
            finalDamage *= this.headshotMultiplier;
        }
        target.hurt(source, finalDamage);
        NeoForge.EVENT_BUS.post(new com.gugan.api.BulletHitEvent(this, target, finalDamage));

        Vec3 hit = result.getLocation();
        serverLevel.sendParticles(ParticleTypes.CRIT,
                hit.x, hit.y, hit.z, 10, 0.1D, 0.1D, 0.1D, 0.12D);
    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        super.onHitBlock(result);
        if (this.level() instanceof ServerLevel serverLevel) {
            Vec3 hit = result.getLocation();
            serverLevel.sendParticles(ParticleTypes.CRIT,
                    hit.x, hit.y, hit.z, 6, 0.1D, 0.1D, 0.1D, 0.05D);
        }
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        if (compound.contains("Damage")) {
            this.damage = compound.getFloat("Damage");
        }
        if (compound.contains("HeadshotMultiplier")) {
            this.headshotMultiplier = compound.getFloat("HeadshotMultiplier");
        }
        if (compound.contains("MaxLifeTicks")) {
            this.maxLifeTicks = compound.getInt("MaxLifeTicks");
        }
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putFloat("Damage", this.damage);
        compound.putFloat("HeadshotMultiplier", this.headshotMultiplier);
        compound.putInt("MaxLifeTicks", this.maxLifeTicks);
    }
}
