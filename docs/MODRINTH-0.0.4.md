# GuGan 0.0.4-ALPHA

Обновление оружейного мода **GuGan** для **Minecraft 1.21.1 / NeoForge**.

## Что нового

### Desert Eagle и ПКМ (PKM)

- **Desert Eagle** — полуавтоматический пистолет под `.50 AE`: 12 урона, 7 патронов в магазине, 18 тиков между выстрелами, хедшот ×2.0.
- **ПКМ (PKM)** — автоматический пулемёт под `7.62×54mmR`: 5.0 урона, 40 патронов, очередь каждые 3 тика, хедшот ×1.2. Внутренний ID — `machine_gun`.
- У каждого оружия свои патроны, гильзы, звуки выстрела и перезарядки, время перезарядки, магазин и настройка прицеливания.

### Боеприпасы и крафт

- Новые патроны и гильзы `.50 AE` и `7.62×54mmR`.
- Новый компонент — **механизм подачи ленты** (`belt_feed`).
- Оружейный верстак расширен до **10 рецептов** на 4 страницах с 5 ячейками ингредиентов.
- В обычном верстаке крафтятся сам оружейный верстак и железная шестерёнка; всё оружие, патроны и гильзы — только на оружейном верстаке.

### Звуки, пули и интерфейс

- Новые звуки выстрела и перезарядки для Desert Eagle и PKM.
- Пули вылетают от **ствола**, наводятся в точку под прицелом и плавно проявляются в первые тики, чтобы не перекрывать обзор.
- Обновлены слоты оружия в прицеле: HUD боезапаса остаётся видимым, хотбар и прицел скрываются; щит в левой руке не блокирует урон при прицеливании.
- Исправлено обновление инвентаря после крафта.
- Длинные названия на карточках и в правой панели верстака больше не вылезают за границы.

### Модели и стиль

- Новая модель и recolored-текстуры **M1911** в сине-стальном стиле.
- Новая модель и recolored-текстуры **Desert Eagle**.
- Модель **PKM** с шестью текстурами.
- UV моделей приведены к диапазону 0–16, недопустимые углы поворота убраны.

## Управление

- **ЛКМ** — выстрел; для ПКМ — автоматический огонь при удержании.
- **ПКМ** — удерживать прицеливание.
- **R** — перезарядка.
- В креативе патроны не расходуются, гильзы не возвращаются.

## Установка

1. Установите **NeoForge 21.1.x** для Minecraft **1.21.1**.
2. Положите `gugan-0.0.4-ALPHA.jar` в папку `mods`.
3. Мод нужен на клиенте и сервере.

## Совместимость

Minecraft 1.21.1, NeoForge 21.1.233 (подойдёт 21.1.x), Java 21.

## Известные ограничения

Нет анимации перезарядки и отдачи, накопления разброса, перегрева и обвесов; API аддонов экспериментальный; конфига пока нет.

---

## English

**GuGan 0.0.4-ALPHA** for Minecraft 1.21.1 / NeoForge.

### What's new

- **Desert Eagle:** .50 AE, 12 damage, 7-round magazine, 18-tick semi-auto, ×2.0 headshot.
- **PKM (`machine_gun`):** 7.62×54mmR, 5.0 damage, 40-round magazine, automatic fire every 3 ticks, ×1.2 headshot.
- Added .50 AE and 7.62×54mmR ammunition and casings, plus the belt-feed mechanism.
- Gun workbench expanded to 10 recipes on 4 pages with 5 ingredient slots.
- Custom shot/reload sounds, per-gun ADS settings, new models and recolored M1911/Desert Eagle textures.
- Bullets now spawn at the muzzle, converge on the crosshair target and fade in during their first ticks.
- ADS HUD, workbench inventory sync, shield-in-ADS and workbench text overflow fixes.

### Controls

LMB fires (hold for PKM auto-fire); hold RMB to aim; R reloads. Creative mode uses infinite ammo and produces no casings.

### Installation

Install NeoForge 21.1.x for Minecraft 1.21.1, put `gugan-0.0.4-ALPHA.jar` in `mods`, and install it on both client and server.

### Known limitations

No reload animation, recoil, cumulative spread, overheating, attachments or config yet; addon API is experimental.
