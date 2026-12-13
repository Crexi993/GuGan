package com.gugan.api;

import com.gugan.entity.BulletEntity;
import net.minecraft.world.entity.Entity;
import net.neoforged.bus.api.Event;

/** Fired after a GuGan bullet damages an entity. */
public class BulletHitEvent extends Event {
    private final BulletEntity bullet;
    private final Entity target;
    private final float damage;

    public BulletHitEvent(BulletEntity bullet, Entity target, float damage) {
        this.bullet = bullet;
        this.target = target;
        this.damage = damage;
    }

    public BulletEntity getBullet() {
        return bullet;
    }

    public Entity getTarget() {
        return target;
    }

    public float getDamage() {
        return damage;
    }
}
