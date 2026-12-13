# GuGan Addon API

API version: **1** (experimental until GuGan 1.0.0).
Minecraft 1.21.1, NeoForge 21.1.x.

## Dependency

For a local prototype build:

```groovy
dependencies {
    compileOnly files("libs/gugan-0.0.2-PROTOTYPE.jar")
}
```

For runtime, the player must install GuGan in `mods`.

## Public API

Package `com.gugan.api`:

- `GuGanAPI` — helpers:
  - `isGun(ItemStack)`;
  - `getAmmo(ItemStack)`;
  - `setAmmo(ItemStack, int)`;
  - `getCapacity(ItemStack)`;
  - `API_VERSION`.
- `GunFiredEvent` — after a gun shoots.
- `GunReloadEvent` — after a gun is reloaded; exposes loaded rounds.
- `BulletHitEvent` — after a bullet damages an entity.

The gun base class is `com.gugan.item.GunItem`, stats are
`com.gugan.item.GunStats` (damage, cooldown, range, headshot multiplier,
ammo capacity). The ammo component is `gugan:ammo`.

## Example gun

```java
public class LaserPistolItem extends GunItem {
    public LaserPistolItem(Item.Properties properties, Supplier<? extends Item> ammo) {
        super(properties, new GunStats(6.0F, 10, 40.0D, 1.5F, 7), ammo);
    }
}
```

Register it with your own `DeferredRegister.Items`:

```java
public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems("myaddon");

public static final DeferredItem<LaserPistolItem> LASER_PISTOL =
        ITEMS.registerItem("laser_pistol",
                props -> new LaserPistolItem(props, MyItems.AMMO),
                new Item.Properties().stacksTo(1));
```

The gun will use the standard reload key, HUD, internal ammo and bullet
logic from GuGan.

## Events

```java
NeoForge.EVENT_BUS.addListener((GunFiredEvent event) -> {
    // event.getPlayer(), event.getGun()
});

NeoForge.EVENT_BUS.addListener((GunReloadEvent event) -> {
    // event.getLoaded()
});
```

## Notes

- GuGan 0.0.2 has **no separate magazine item**; rounds are loaded directly
  into the gun with R.
- Ammo must be an item supplied to the gun constructor. A tag-based ammo
  system is planned for a later version.
- Do not reuse GuGan textures/models without permission; see
  `LICENSE-ASSETS`.
- Addons are allowed without asking; see `ADDON_POLICY.md`.
