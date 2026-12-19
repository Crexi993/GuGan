# Modrinth upload metadata — GuGan

> **Текущая опубликованная версия: 0.0.3-ALPHA.** Описание проекта и Summary ниже — для неё.
> Полное описание линейки 0.0.4 (актуальный черновик 0.0.4.3) сохранено в `docs/MODRINTH-0.0.4-PENDING.md`; ставить его на страницу можно только после публикации версии 0.0.4.x.

## Project

- **Name:** GuGan
- **Summary (RU):** GuGan — ранний оружейный мод для NeoForge 1.21.1: M1911 под .45 ACP, магазин на 7 патронов, перезарядка R, прицеливание, гильзы, кастомные звуки, HUD боезапаса и оружейный верстак.
- **Summary (EN):** GuGan is an early NeoForge 1.21.1 weapon mod with an M1911, .45 ACP ammo and casings, a 7-round magazine, R reload, aiming, ammo HUD, custom sounds and a two-block gun workbench.
- **Summary length:** RU — 180 chars, EN — 178 chars (Modrinth limit: 256).
- **Project type:** Mod
- **Loaders:** NeoForge
- **Game versions:** 1.21.1
- **Environment:** Client and server (required on both)
- **License:** MIT (code); assets All Rights Reserved
- **Icon:** `exports/GuGan-icon-512.png` (512×512)
- **Source:** https://github.com/Crexi993/GuGan

## Categories

- Equipment
- Game Mechanics
- Utility

## Required dependency

- NeoForge 21.1.x for Minecraft 1.21.1

## Version files

| Version | File | Channel |
|---|---|---|
| 0.0.1-PROTOTYPE | `build/libs/gugan-0.0.1-PROTOTYPE.jar` | Beta |
| 0.0.2-PROTOTYPE | `build/libs/gugan-0.0.2-PROTOTYPE.jar` | Beta |
| 0.0.3-ALPHA | `build/libs/gugan-0.0.3-ALPHA.jar` | Alpha — uploaded/current |
| 0.0.4-ALPHA | `build/libs/gugan-0.0.4-ALPHA.jar` | Alpha — pending upload |
| 0.0.4.1-ALPHA | `build/libs/gugan-0.0.4.1-ALPHA.jar` | Alpha — pending upload |
| 0.0.4.2-ALPHA | `build/libs/gugan-0.0.4.2-ALPHA.jar` | Alpha — do not upload (bad ammo recipe) |
| 0.0.4.3-ALPHA | `build/libs/gugan-0.0.4.3-ALPHA.jar` | Alpha — pending upload |

All versions target Minecraft 1.21.1 and NeoForge.

## Version descriptions

- 0.0.1: `docs/MODRINTH-0.0.1.md`
- 0.0.2: `docs/MODRINTH-0.0.2.md`
- 0.0.3: `docs/MODRINTH-0.0.3.md`
- 0.0.4: `docs/MODRINTH-0.0.4.md`
- 0.0.4.1: `docs/MODRINTH-0.0.4.1.md`
- 0.0.4.2: `docs/MODRINTH-0.0.4.2.md`
- 0.0.4.3: `docs/MODRINTH-0.0.4.3.md`

## Pending 0.0.4.x project description

`docs/MODRINTH-0.0.4-PENDING.md` — показывать только после публикации 0.0.4.x.  
Текущее описание проекта: `docs/MODRINTH.md` (0.0.3-ALPHA).

## Main description

`docs/MODRINTH.md`.

## Gallery suggestions

1. M1911 в руке / в прицеле.
2. Оружейный верстак с карточками M1911, гильз .45 ACP и патронов .45 ACP.
3. Выстрел M1911 с гильзой и HUD `7 / 7`.
4. Рецепт гильз .45 ACP и патронов .45 ACP.
5. M1911 без прочности / HUD с запасом `+N`.

## Changelog for version form

### 0.0.4.3-ALPHA

- Fixed the PKM ammo recipe: **16 casings + 1 gunpowder → 16 rounds**.
  The 0.0.4.2 recipe (8 casings → 16 rounds) was a mistake that multiplied
  casings.
- 7.62×54mmR casings still craft 32 per `1 iron ingot + 1 nugget`.
  A full 40-round PKM magazine costs 2 casing crafts and 3 ammo crafts:
  2 iron ingots, 2 nuggets and 3 gunpowder.

### 0.0.4.2-ALPHA

- PKM ammunition is cheaper: 1 iron ingot + 1 iron nugget → 32 7.62×54mmR
  casings (was 16). Its 8 casings → 16 rounds recipe was corrected in 0.0.4.3.

### 0.0.4.1-ALPHA

- Fixed the gun workbench showing stale ingredient counts after crafting.
  The server now sends the complete player-inventory state immediately, so
  consumed resources disappear from the open workbench GUI without moving an
  item or reopening the screen.

### 0.0.4-ALPHA

- Added Desert Eagle (.50 AE, 12 damage, 7 rounds, 18-tick semi-auto).
- Added PKM (`machine_gun`, 7.62×54mmR, 40 rounds, 3-tick automatic fire, 5.0 damage).
- Added .50 AE and 7.62×54mmR ammo and casings, plus the belt-feed mechanism.
- Workbench expanded to 10 recipes, 4 pages of 3 cards and 5 ingredient slots.
- Added per-gun ADS positions/rotation, new models and recolored textures,
  custom shot/reload sounds, muzzle-spawned bullets and first-impact fade-in.
- Fixed ADS HUD, workbench inventory sync, shield blocking in ADS and GUI text overflow.

### 0.0.3-ALPHA

- Left click fires; right click holds aim (tighter spread and narrower FOV).
- Smaller muzzle flash and custom M1911 shot/reload sounds.
- Added `.45 ACP` casing: 1 iron ingot + 1 nugget → 32; 8 casings + gunpowder → 8 rounds.
- 90% of casings are recovered.
- Added the two-block gun workbench with a gridless GUI.
- M1911, casing and ammo recipes moved to the workbench; old grid recipes removed.
- Version naming switched from PROTOTYPE to ALPHA.

### 0.0.2-PROTOTYPE

- 7-round internal magazine.
- R reload (1 second, partial reload).
- Compact text HUD (left main hand, right offhand).
- No durability; 0.0.1 guns migrate.
- Bullet speed 6 blocks/tick.
- Model: slide extended, rear gap/extra sight removed, UV 0–16.
- Larger inventory icon.
- Addon API, MIT code license, ARR assets.

### 0.0.1-PROTOTYPE

- Initial release: M1911, .45 ACP, iron gear.
- Three recipes and GuGan creative tab.
- Flying bullet with damage and headshots.
