# Changelog

## 0.0.4.3-ALPHA

- Corrected the PKM ammo recipe from 0.0.4.2: **16 casings + 1 gunpowder -> 16 rounds**
  (the earlier 8 casings -> 16 rounds was a mistake and multiplied casings).
- 7.62×54mmR casings still craft 32 per `1 iron ingot + 1 nugget`.
  A full 40-round PKM magazine still costs 2 casing crafts and 3 ammo crafts:
  2 iron ingots, 2 nuggets and 3 gunpowder.

## 0.0.4.2-ALPHA

- Made PKM ammunition cheaper because a 40-round magazine needs many rounds:
  `1 iron ingot + 1 iron nugget -> 32` 7.62×54mmR casings (was 16), and
  `8 casings + 1 gunpowder -> 16` rounds (was 8).
- A full 40-round PKM magazine now takes 2 casing crafts and 3 ammo crafts
  (2 iron ingots, 2 nuggets, 3 gunpowder) instead of 3 casing crafts and
  5 ammo crafts (3 ingots, 3 nuggets, 5 gunpowder).

## 0.0.4.1-ALPHA

- Fixed the gun workbench showing stale ingredient counts after crafting:
  the server now sends the complete player-inventory state immediately, so
  consumed iron, nuggets, casings and other ingredients disappear from the
  open workbench GUI without moving items or reopening the screen.

## 0.0.4-ALPHA

- Added Desert Eagle (.50 AE, 7 rounds, 12 damage, 18-tick semi-auto).
- Added PKM (`machine_gun`, 7.62x54mmR, 40 rounds, 3-tick automatic fire, 5.0 damage).
- Added .50 AE and 7.62x54mmR ammunition and casings, plus the Belt Feed Mechanism.
- Extended the workbench to 10 recipes, 3 cards per page and 5 ingredient slots.
- Added new HUD/reload metadata, automatic fire and per-gun casing/ammo handling.
- Fixed the ADS HUD, workbench inventory sync and shield blocking while aiming.
- Added new recolored models/textures for the M1911 and Desert Eagle, and the
  new PKM model with six 32×32 textures.
- Added real shot and reload sounds for the M1911, Desert Eagle and PKM
  (sources and licenses: `docs/SOUND-CREDITS.md`).
- Added per-gun ADS offsets and rotation, plus client-only `/ads` tuning
  commands (`/ads on`, `/ads off`, `/ads move`, `/ads rot`, `/ads undo`,
  `/ads reset`, `/ads copy`, and more).
- Bullets now spawn at the muzzle, aim at the target under the crosshair and
  fade in during their first ticks instead of blocking the view.
- Tuned PKM: 5.0 damage, 3.5° hip / 1.0° ADS spread, `adsX=-0.405`, `adsY=0.105`.
- Tuned workbench labels to fit card widths and wrapped long item names.

## 0.0.3-ALPHA

- Left click fires; right click holds the aim (aiming reduces spread and FOV).
- Smaller muzzle flash; custom M1911 shot and reload sounds.
- New `.45 ACP` casing item: 1 iron ingot + 1 nugget -> 32 casings.
- 8 casings + 1 gunpowder -> 8 rounds. 90% of casings are recovered.
- Added the 2-block-wide gun workbench with a gridless GUI.
- Workbench recipes: M1911, casings and ammo; old grid recipes removed.
- Version naming switched from `PROTOTYPE` to `ALPHA`.
- Third-person grip and first-person position adjusted.

## 0.0.2-PROTOTYPE

- Added a 7-round internal magazine to the M1911.
- Shooting now consumes rounds from the gun, not directly from the inventory.
- Added R reloading (1 second, partial reloads, offhand support).
- Improved the M1911 model: slide extended rearward, rear sight removed, front
  strap gap filled, centered display.
- Made the inventory/hotbar gun icon larger.
- Added a compact text HUD above the hotbar (left for main hand, right for offhand).
- Bullets are twice as fast: 6 blocks/tick.
- Removed pistol durability; existing 0.0.1 guns are migrated.
- Added the public addon API, events, licenses and addon policy.
- Fixed the in-game texture: model UVs converted from 0–32 to 0–16 so the gun
  no longer samples neighboring blocks from the atlas.
- Added colored 32x32 pistol and bullet textures.
- Added a new .45 ACP inventory icon and a mod icon.

## 0.0.1-PROTOTYPE

- Initial prototype: M1911 pistol, .45 ACP ammo, iron gear.
- Three crafting recipes and the GuGan creative tab.
- Flying bullet entity with damage and headshots.
