package com.gugan.client;

import com.gugan.item.GunItem;
import net.minecraft.core.registries.BuiltInRegistries;

import java.util.ArrayDeque;
import java.util.Deque;

/** Client-only live ADS offset tuning state. */
public final class AdsTuner {
    private static boolean enabled;
    private static String gunId = "";
    private static float x;
    private static float y;
    private static float pitch;
    private static float yaw;
    private static float roll;
    private static float baseX;
    private static float baseY;
    private static float basePitch;
    private static float baseYaw;
    private static float baseRoll;
    private static final Deque<float[]> HISTORY = new ArrayDeque<>();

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
        reset();
    }

    public static void disable() {
        enabled = false;
    }

    public static void ensureGun(GunItem gun) {
        String id = BuiltInRegistries.ITEM.getKey(gun).toString();
        if (!id.equals(gunId)) {
            gunId = id;
            baseX = gun.adsX();
            baseY = gun.adsY();
            basePitch = gun.adsPitch();
            baseYaw = gun.adsYaw();
            baseRoll = gun.adsRoll();
            x = baseX;
            y = baseY;
            pitch = basePitch;
            yaw = baseYaw;
            roll = baseRoll;
            HISTORY.clear();
        }
    }

    public static void set(float newX, float newY) {
        pushHistory();
        x = newX;
        y = newY;
    }

    public static void move(float dx, float dy) {
        pushHistory();
        x += dx;
        y += dy;
    }

    public static void setRotation(float newPitch, float newYaw, float newRoll) {
        pushHistory();
        pitch = newPitch;
        yaw = newYaw;
        roll = newRoll;
    }

    public static void moveRotation(float dx, float dy, float dz) {
        pushHistory();
        pitch += dx;
        yaw += dy;
        roll += dz;
    }

    public static void reset() {
        x = baseX;
        y = baseY;
        pitch = basePitch;
        yaw = baseYaw;
        roll = baseRoll;
        HISTORY.clear();
    }

    public static boolean undo() {
        float[] previous = HISTORY.pollLast();
        if (previous == null) {
            return false;
        }
        x = previous[0];
        y = previous[1];
        pitch = previous[2];
        yaw = previous[3];
        roll = previous[4];
        return true;
    }

    private static void pushHistory() {
        if (HISTORY.size() >= 50) {
            HISTORY.removeFirst();
        }
        HISTORY.addLast(new float[]{x, y, pitch, yaw, roll});
    }
}
