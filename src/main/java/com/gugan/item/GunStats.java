package com.gugan.item;

/**
 * Immutable balance values for a firearm.
 *
 * @param damage             damage per hit, in half-hearts
 * @param cooldownTicks      delay between shots, in game ticks (20 ticks = 1 second)
 * @param range              maximum bullet travel distance, in blocks
 * @param headshotMultiplier damage multiplier for hits to the upper 20% of a mob
 * @param ammoCapacity       rounds in the internal magazine
 * @param hipSpread          bullet inaccuracy when firing from the hip
 * @param aimSpread          bullet inaccuracy while aiming
 */
public record GunStats(float damage, int cooldownTicks, double range,
                       float headshotMultiplier, int ammoCapacity,
                       float hipSpread, float aimSpread) {
}
