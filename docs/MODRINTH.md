# GuGan 0.0.3-ALPHA

**GuGan** — ранний оружейный мод для **Minecraft 1.21.1 / NeoForge 21.1.x**. Добавляет пистолет M1911 под патрон .45 ACP, гильзы, оружейный верстак, прицеливание, HUD боезапаса, звуки и летящие пули.

> Ранний прототип. Модели, баланс и API могут меняться до версии 1.0.0.

## Что уже есть

- **M1911** с внутренним магазином на **7 патронов**; у пистолета нет прочности — он не ломается.
- **Патроны .45 ACP** заряжаются прямо в пистолет.
- **Перезарядка на R** — около 1 секунды; можно зарядить меньше 7 патронов.
- **ЛКМ — выстрел, ПКМ — удержание прицела.** В прицеле разброс уменьшается, FOV сужается.
- **Компактный HUD** у хотбара: `7 / 7` и общий запас `+N`, например `+65`. Слева — если пистолет в правой руке, справа — если в левой.
- **Летящая пуля** с уроном и хедшотом ×1.5.
- **Гильзы .45 ACP:** после выстрела возвращается 90% гильз, остальные 10% ломаются.
- **Кастомные звуки M1911** — выстрел и перезарядка; вспышка выстрела уменьшена.
- **Оружейный верстак** на два блока с интерфейсом без сетки 3×3.
- **Русский и английский языки.**
- **Экспериментальный API** для аддонов.

> В 0.0.3 доступен только M1911. Desert Eagle, PKM, патроны .50 AE и 7.62×54mmR появятся в следующих версиях.

## Характеристики M1911

| Параметр | Значение |
|---|---|
| Урон | 7.0 |
| Интервал между выстрелами | 12 тиков |
| Дальность | 48 блоков |
| Хедшот | ×1.5 |
| Магазин | 7 патронов |
| Разброс от бедра | 2.0° |
| Разброс в прицеле | 0.25° |
| Перезарядка | 20 тиков (около 1 секунды) |

## Управление

| Действие | Клавиша |
|---|---|
| Выстрел | ЛКМ |
| Прицеливание (удерживать) | ПКМ |
| Выстрел в прицеле | ЛКМ + ПКМ |
| Перезарядка | R |
| Открыть оружейный верстак | ПКМ по верстаку |
| Открыть инвентарь | E |

- В прицеле скрываются хотбар, прицел и название выбранного предмета, но счётчик боезапаса остаётся видимым.
- В креативе патроны не тратятся, перезарядка бесплатна, гильзы не возвращаются.

## Боезапас, гильзы и пули

- Выстрел тратит патрон из внутреннего магазина пистолета, а не напрямую из инвентаря.
- **R** заряжает магазин патронами `.45 ACP` из инвентаря, включая левую руку. Можно зарядить меньше 7 патронов, если патронов не хватает.
- Автоматической перезарядки нет.
- После выстрела возвращается **90% гильз**; остальные 10% ломаются. При полном инвентаре гильза падает на землю.
- Пуля летит со скоростью **6 блоков/тик**, наносит урон с хедшотом ×1.5 и оставляет короткий след из частиц.

## Крафты

### Обычный верстак

**Оружейный верстак** — 4 железных слитка, 4 дубовые доски и 1 обычный верстак:

```text
I P I
P C P
I P I
```

`I` — железный слиток, `P` — дубовые доски, `C` — обычный верстак.

**Железная шестерёнка** — 4 железных слитка крестом и 1 железный самородок в центре:

```text
  I
I N I
  I
```

`I` — железный слиток, `N` — железный самородок.

### Оружейный верстак

Открывается правым кликом. Занимает два блока и содержит **3 рецепта** в интерфейсе без сетки 3×3.

| Рецепт | Ингредиенты | Результат |
|---|---|---|
| M1911 | 4 железных слитка, 1 железный блок, 2 железные шестерёнки | 1 M1911 |
| Гильзы .45 ACP | 1 железный слиток, 1 железный самородок | 32 гильзы |
| Патроны .45 ACP | 8 гильз .45 ACP, 1 порох | 8 патронов |

Обычных рецептов 3×3 для пистолета, патронов и гильз нет — только оружейный верстак. Старые рецепты из 0.0.1–0.0.2 заменены этой системой.

## Звуки

- `gugan:m1911_shot` — выстрел M1911.
- `gugan:m1911_reload` — перезарядка M1911.

Источники и лицензии — в `docs/SOUND-CREDITS.md` в исходниках.

## Установка

1. Установите **NeoForge 21.1.x** для Minecraft **1.21.1**.
2. Положите `gugan-0.0.3-ALPHA.jar` в папку `mods`.
3. Мод нужен и на клиенте, и на сервере.

## Совместимость

| Компонент | Версия |
|---|---|
| Minecraft | 1.21.1 |
| NeoForge | 21.1.233 (подойдёт 21.1.x) |
| Java | 21 |
| Сторона | клиент + сервер |

## Для аддонов

В моде есть пакет `com.gugan.api`:

- `GuGanAPI` — получить/установить патроны, узнать ёмкость;
- `GunFiredEvent` — после выстрела;
- `GunReloadEvent` — после перезарядки;
- `BulletHitEvent` — после попадания пули.

Базовый класс оружия — `GunItem`, параметры — `GunStats`. API версии 1 экспериментальный до 1.0.0. Пример и правила — `docs/ADDONS.md` и `ADDON_POLICY.md` в исходниках.

## Лицензия

- **Код** — MIT.
- **Текстуры, модели и иконки** — All Rights Reserved.
- Аддоны можно делать без разрешения, но нельзя переиспользовать ассеты GuGan.

Подробности — в файлах `LICENSE`, `LICENSE-ASSETS` и `ADDON_POLICY.md` в исходниках.

## Известные ограничения

- Нет анимации перезарядки, отдачи и накопления разброса от очереди.
- Нет перегрева и обвесов.
- Конфиг пока не вынесен в файл.
- API экспериментальный и может меняться до 1.0.0.
- Поддерживается только Minecraft 1.21.1.

## История версий

### 0.0.3-ALPHA

- ЛКМ — выстрел, ПКМ — удержание прицела: уменьшение разброса и FOV.
- Новые кастомные звуки M1911 — выстрел и перезарядка; вспышка уменьшена.
- Добавлены гильзы .45 ACP: 1 слиток + 1 самородок → 32 гильзы; 8 гильз + 1 порох → 8 патронов; возврат 90%.
- Добавлен оружейный верстак на два блока с GUI без сетки 3×3.
- Рецепты M1911, гильз и патронов перенесены на оружейный верстак.
- Скорректированы положение оружия в руке и хват от третьего лица.

### 0.0.2-PROTOTYPE

- Внутренний магазин на 7 патронов, перезарядка R, HUD, отсутствие прочности.
- Пуля ускорена до 6 блоков/тик.
- Улучшена модель M1911, UV переведены в 0–16.
- API для аддонов и лицензии.

### 0.0.1-PROTOTYPE

- Первый прототип: M1911, патроны .45 ACP, шестерёнка.
- Три крафта, вкладка GuGan, летящая пуля.

## English

**GuGan 0.0.3-ALPHA** is an early weapon mod for **Minecraft 1.21.1 / NeoForge 21.1.x**. It adds the M1911 pistol, .45 ACP rounds and casings, a gun workbench, aiming, an ammo HUD, custom sounds and travelling bullets.

> Early prototype. Models, balance and API may change before 1.0.0.

> Version 0.0.3 contains the M1911 only. Desert Eagle, PKM, .50 AE and 7.62×54mmR are planned for later versions.

### Features

- **M1911** with a **7-round internal magazine**; the pistol has no durability and never breaks.
- **.45 ACP rounds** are loaded directly into the pistol.
- Press **R** to reload (about 1 second; partial reloads are allowed).
- **LMB fires; hold RMB to aim.** Aiming reduces spread and narrows the FOV.
- **Compact HUD** above the hotbar: `7 / 7` and total reserve `+N` (for example `+65`), left for the main hand and right for the offhand.
- **Flying bullets** with damage and ×1.5 headshots.
- **.45 ACP casings:** 90% are recovered after firing, 10% break.
- **Custom M1911 sounds** for shot and reload; smaller muzzle flash.
- **Two-block gun workbench** with a gridless GUI.
- **English and Russian** localization.
- **Experimental addon API.**

### M1911 stats

| Stat | Value |
|---|---|
| Damage | 7.0 |
| Fire interval | 12 ticks |
| Range | 48 blocks |
| Headshot | ×1.5 |
| Magazine | 7 rounds |
| Hip spread | 2.0° |
| ADS spread | 0.25° |
| Reload | 20 ticks (about 1 second) |

### Controls

| Action | Key |
|---|---|
| Fire | LMB |
| Aim (hold) | RMB |
| Aimed shot | LMB + RMB |
| Reload | R |
| Open the gun workbench | RMB on the workbench |
| Open inventory | E |

In ADS, the hotbar, crosshair and selected-item name are hidden, but the ammo counter stays visible. Creative mode does not consume ammo or produce casings.

### Ammo, casings and bullets

Shots consume rounds from the pistol's internal magazine. Press **R** to load `.45 ACP` rounds from the inventory, including the offhand; partial reloads are allowed and there is no automatic reload. 90% of casings are recovered, 10% break, and a full inventory drops the casing on the ground. Bullets travel at 6 blocks/tick, deal damage with ×1.5 headshots and leave a short particle trail.

### Crafting

Vanilla crafting:

- **Gun workbench:** 4 iron ingots, 4 oak planks and 1 crafting table in the pattern `IPI / PCP / IPI` (`I` iron ingot, `P` oak planks, `C` crafting table).
- **Iron gear:** 4 iron ingots around 1 iron nugget.

Gun workbench (3 recipes, gridless GUI):

| Recipe | Ingredients | Result |
|---|---|---|
| M1911 | 4 iron ingots, 1 iron block, 2 iron gears | 1 M1911 |
| .45 ACP casings | 1 iron ingot, 1 iron nugget | 32 casings |
| .45 ACP rounds | 8 .45 ACP casings, 1 gunpowder | 8 rounds |

There are no vanilla 3×3 recipes for the pistol, rounds or casings; they are crafted only at the gun workbench. The old 0.0.1–0.0.2 recipes were replaced by this system.

### Sounds

- `gugan:m1911_shot` — M1911 shot.
- `gugan:m1911_reload` — M1911 reload.

Sources and licenses are listed in `docs/SOUND-CREDITS.md` in the source repository.

### Installation

1. Install **NeoForge 21.1.x** for Minecraft **1.21.1**.
2. Put `gugan-0.0.3-ALPHA.jar` into the `mods` folder.
3. The mod is required on both the client and the server.

### Compatibility

Minecraft 1.21.1, NeoForge 21.1.233 (21.1.x), Java 21, client + server.

### Addons and license

The experimental API v1 is in `com.gugan.api`: `GuGanAPI`, `GunFiredEvent`, `GunReloadEvent`, `BulletHitEvent`; `GunItem` and `GunStats` are the base classes. See `docs/ADDONS.md` and `ADDON_POLICY.md` in the source.

Code: MIT. Textures, models and icons: All Rights Reserved. Addons are allowed, but GuGan assets may not be reused.

### Known limitations

No reload animation, recoil or cumulative spread; no overheating or attachments; no config file yet. The addon API is experimental until 1.0.0. Minecraft 1.21.1 only.

### Version history

- **0.0.3-ALPHA:** LMB fire and RMB aim, custom M1911 sounds, .45 ACP casings, two-block gun workbench, recipes moved to the workbench.
- **0.0.2-PROTOTYPE:** 7-round magazine, R reload, HUD, no durability, bullet speed 6 blocks/tick, improved M1911 model, addon API and licenses.
- **0.0.1-PROTOTYPE:** initial M1911, .45 ACP, iron gear, three recipes and the GuGan creative tab.
