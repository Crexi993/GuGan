package com.gugan.client;

import com.gugan.item.GunItem;
import net.minecraft.core.registries.BuiltInRegistries;

/** Client-only live ADS offset tuning state. */
public final class AdsTuner {
    private static boolean enabled;
    private static String gunId = "";
    private static float x;
    private static float y;
    private static float pitch;
    private static float yaw;
    private static float roll;

    private AdsTuner() {
    }

    public static boolean isEnabled() {
        return enabled;
    }

    public static String gunId() {
        return gunId;
    }

    public static float x() {
        return x;
    }

    public static float y() {
        return y;
    }

    public static float pitch() {
        return pitch;
    }

    public static float yaw() {
        return yaw;
    }

    public static float roll() {
        return roll;
    }

    public static void enable(GunItem gun) {
        ensureGun(gun);
        enabled = true;
    }

    public static void disable() {
        enabled = false;
    }

    public static void ensureGun(GunItem gun) {
        String id = BuiltInRegistries.ITEM.getKey(gun).toString();
        if (!id.equals(gunId)) {
            gunId = id;
            x = gun.adsX();
            y = gun.adsY();
            pitch = gun.adsPitch();
            yaw = gun.adsYaw();
            roll = gun.adsRoll();
        }
    }

    public static void set(float newX, float newY) {
        x = newX;
        y = newY;
    }

    public static void move(float dx, float dy) {
        x += dx;
        y += dy;
    }

    public static void setRotation(float newPitch, float newYaw, float newRoll) {
        pitch = newPitch;
        yaw = newYaw;
        roll = newRoll;
    }

    public static void moveRotation(float dx, float dy, float dz) {
        pitch += dx;
        yaw += dy;
        roll += dz;
    }
}
