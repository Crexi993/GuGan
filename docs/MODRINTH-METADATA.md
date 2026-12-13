# Modrinth upload metadata — GuGan

## Project

- **Name:** GuGan
- **Summary (RU):** Прототип оружейного мода для NeoForge 1.21.1: M1911, патроны .45 ACP, магазин на 7, перезарядка R, HUD и летящие пули.
- **Summary (EN):** A small NeoForge 1.21.1 weapon prototype: M1911, .45 ACP rounds, 7-round magazine, R reload, ammo HUD and flying bullets.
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

Both versions target Minecraft 1.21.1 and NeoForge.

## Version descriptions

- 0.0.1: `docs/MODRINTH-0.0.1.md`
- 0.0.2: `docs/MODRINTH-0.0.2.md`

## Main description

`docs/MODRINTH.md`.

## Gallery suggestions

1. Пистолет в руке (первое лицо) — `exports/gun-in-hand-preview.png`.
2. HUD с `7 / 7` и `+65` — сделать скриншот днём.
3. Крафт M1911 в верстаке.
4. Патроны .45 ACP и шестерёнка.
5. Летящая пуля / выстрел.

## Changelog for version form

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
