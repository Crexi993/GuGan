# GuGan 0.0.4.3-ALPHA

**GuGan** — ранний оружейный мод для **Minecraft 1.21.1 / NeoForge 21.1.x**.
Добавляет три ствола — M1911, Desert Eagle и ПКМ (PKM), три калибра патронов,
гильзы, механизм подачи ленты, оружейный верстак, HUD боезапаса, звуки,
летящие пули и экспериментальный API для аддонов.

> Ранний прототип. Модели, баланс и API могут меняться до версии 1.0.0.

## Оружие

| Оружие | Калибр | Урон | Интервал | Дальность | Хедшот | Магазин | Разброс: бедро / ADS | Перезарядка |
|---|---|---:|---:|---:|---:|---:|---:|---:|
| M1911 | .45 ACP | 7.0 | 12 тиков | 48 | ×1.5 | 7 | 2.0° / 0.25° | 20 тиков (≈1 с) |
| Desert Eagle | .50 AE | 12.0 | 18 тиков | 56 | ×2.0 | 7 | 3.0° / 0.35° | 26 тиков (≈1.3 с) |
| ПКМ (PKM) | 7.62×54mmR | 5.0 | 3 тика | 64 | ×1.2 | 40 | 3.5° / 1.0° | 50 тиков (≈2.5 с) |

- M1911 и Desert Eagle — полуавтоматические: один выстрел на нажатие ЛКМ.
- PKM — автоматический пулемёт: стреляет, пока удерживается ЛКМ; магазин на 40 патронов.
- У всего оружия нет прочности — оно не ломается.
- У каждого ствола свои патроны, гильзы, звук выстрела, звук перезарядки, время перезарядки и настройка прицеливания.
- Внутренний ID пулемёта — `machine_gun`, отображаемое имя — **ПКМ (PKM)**.

## Управление

| Действие | Клавиша |
|---|---|
| Выстрел | ЛКМ |
| Прицеливание (удерживать) | ПКМ |
| Выстрел в прицеле | ЛКМ + ПКМ |
| Автоматический огонь ПКМ | удерживать ЛКМ |
| Перезарядка | R |
| Открыть оружейный верстак | ПКМ по верстаку |

- В прицеле разброс сильно уменьшается, FOV сужается.
- В прицеле скрываются хотбар, прицел и название выбранного предмета, но счётчик боезапаса остаётся видимым.
- Щит в левой руке не блокирует урон, пока оружие наведено.
- В креативе патроны не расходуются, перезарядка бесплатна, гильзы не выбрасываются.

## Боезапас, гильзы и пули

- У каждого оружия внутренний магазин. Выстрел расходует патрон из магазина.
- **R** заряжает магазин подходящими патронами из инвентаря, включая левую руку.
- Можно зарядить меньше полного магазина, если патронов не хватает.
- Автоматической перезарядки нет.
- Компактный HUD у хотбара показывает `заряжено / ёмкость` и общий запас `+N`: слева для основной руки, справа для левой.
- После выстрела возвращается **90% гильз**; остальные 10% ломаются. При полном инвентаре гильза падает на землю. В креативе гильзы не появляются.
- Пуля летит со скоростью **6 блоков/тик**, наносит урон с учётом хедшота своего оружия и оставляет короткий след из частиц.
- Пуля стартует у ствола и плавно проявляется в первые тики, чтобы не перекрывать обзор у камеры.

## Звуки

У каждого оружия свои звуки выстрела и перезарядки: `m1911_shot`, `m1911_reload`, `deagle_shot`, `deagle_reload`, `machine_gun_shot`, `machine_gun_reload`. Источники и лицензии — в `docs/SOUND-CREDITS.md` в исходниках.

## Языки

Русский (`ru_ru`) и английский (`en_us`): названия предметов, подсказки, HUD, рецепты, сообщения и подзаголовки звуков.

## Крафты

### Обычный верстак

**Оружейный верстак** — 4 железных слитка, 4 дубовые доски и 1 обычный верстак:

```
I P I
P C P
I P I
```

`I` — железный слиток, `P` — дубовые доски, `C` — верстак.

**Железная шестерёнка** — 4 железных слитка крестом и 1 железный самородок в центре:

```
  I
I N I
  I
```

`I` — железный слиток, `N` — железный самородок.

### Оружейный верстак

Открывается правым кликом. Занимает два блока и содержит **10 рецептов на 4 страницах** (по 3 карточки на страницу), без сетки 3×3. Страницы переключаются стрелками `<` и `>`.

| Рецепт | Ингредиенты | Результат |
|---|---|---|
| M1911 | 4 железных слитка, 1 железный блок, 2 шестерёнки | 1 M1911 |
| Гильзы .45 ACP | 1 железный слиток, 1 железный самородок | 32 гильзы |
| Патроны .45 ACP | 8 гильз .45 ACP, 1 порох | 8 патронов |
| Desert Eagle | 5 железных слитков, 1 железный блок, 2 шестерёнки, 1 порох, 2 красной пыли | 1 Desert Eagle |
| Гильзы .50 AE | 1 железный слиток, 1 железный самородок | 16 гильз |
| Патроны .50 AE | 8 гильз .50 AE, 1 порох | 8 патронов |
| Механизм подачи ленты | 2 железных слитка, 1 шестерёнка, 1 красная пыль | 1 механизм |
| ПКМ (PKM) | 10 железных слитков, 2 железных блока, 2 механизма подачи ленты, 2 алмаза, 4 красной пыли | 1 PKM |
| Гильзы 7.62×54mmR | 1 железный слиток, 1 железный самородок | 32 гильзы |
| Патроны 7.62×54mmR | 16 гильз 7.62×54mmR, 1 порох | 16 патронов |

Обычных рецептов 3×3 для оружия и патронов нет — только оружейный верстак.

## Установка

1. Установите **NeoForge 21.1.x** для Minecraft **1.21.1**.
2. Положите `gugan-0.0.4.3-ALPHA.jar` в папку `mods`.
3. Мод нужен и на клиенте, и на сервере (клиент + сервер).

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
- Нет перегрева и обвесов — они запланированы на 0.0.5.
- Конфиг пока не вынесен в файл.
- API экспериментальный и может меняться до 1.0.0.
- Поддерживается только Minecraft 1.21.1.

## История версий

### 0.0.4.3-ALPHA

- Исправлен рецепт патронов PKM: **16 гильз + 1 порох → 16 патронов**. В 0.0.4.2 по ошибке было 8 гильз на 16 патронов. Гильзы по-прежнему делаются по 32 за 1 слиток + 1 самородок.

### 0.0.4.2-ALPHA

- Патроны 7.62×54mmR для PKM стали дешевле: 1 слиток + 1 самородок → 32 гильзы (было 16); увеличение выхода патронов исправлено в 0.0.4.3.

### 0.0.4.1-ALPHA

- Исправлено обновление счётчиков ресурсов в оружейном верстаке после крафта: ингредиенты теперь исчезают из открытого GUI сразу, без сдвига предметов и повторного открытия.

### 0.0.4-ALPHA

- Добавлены Desert Eagle и пулемёт ПКМ (PKM).
- Добавлены патроны и гильзы `.50 AE` и `7.62×54mmR`, механизм подачи ленты.
- Оружейный верстак расширен до 10 рецептов, 5 ячеек ингредиентов и 4 страниц.
- Добавлены автоматический огонь, отдельные звуки, гильзы, время перезарядки и настройка ADS для каждого оружия.
- Новые модели M1911, Desert Eagle и PKM и recolored-текстуры M1911 и Desert Eagle.
- Пули вылетают от ствола, наводятся в цель и плавно проявляются в первые тики.
- Исправлены HUD в прицеле, синхронизация инвентаря после крафта, щит в ADS и обрезание текста в интерфейсе верстака.

### 0.0.3-ALPHA

- ЛКМ — выстрел, ПКМ — удержание прицела; уменьшение разброса и FOV.
- Новые кастомные звуки M1911, уменьшенная вспышка.
- Предмет «Гильза .45 ACP»; 8 гильз + порох = 8 патронов, возврат 90%.
- Оружейный верстак на два блока с GUI без сетки 3×3.
- Все рецепты M1911 и .45 ACP перенесены на верстак.

### 0.0.2-PROTOTYPE

- Внутренний магазин на 7 патронов, перезарядка R, HUD, отсутствие прочности.
- Пуля ускорена до 6 блоков/тик.
- Улучшена модель M1911, UV переведены в 0–16.
- API для аддонов и лицензии.

### 0.0.1-PROTOTYPE

- Первый прототип: M1911, патроны .45 ACP, шестерёнка.
- Три крафта, вкладка GuGan, летящая пуля.

## English

**GuGan** is an early weapon mod for **Minecraft 1.21.1 / NeoForge 21.1.x**. It adds the M1911, Desert Eagle and PKM machine gun, three calibers, casings, a belt-feed mechanism, a gun workbench, an ammo HUD, custom sounds and travelling bullets.

### Weapons

| Weapon | Caliber | Damage | Interval | Range | Headshot | Magazine | Hip / ADS spread | Reload |
|---|---|---:|---:|---:|---:|---:|---:|---:|
| M1911 | .45 ACP | 7.0 | 12 ticks | 48 | ×1.5 | 7 | 2.0° / 0.25° | 20 ticks (≈1 s) |
| Desert Eagle | .50 AE | 12.0 | 18 ticks | 56 | ×2.0 | 7 | 3.0° / 0.35° | 26 ticks (≈1.3 s) |
| PKM (`machine_gun`) | 7.62×54mmR | 5.0 | 3 ticks | 64 | ×1.2 | 40 | 3.5° / 1.0° | 50 ticks (≈2.5 s) |

M1911 and Desert Eagle are semi-automatic; PKM fires automatically while LMB is held. Guns have no durability and each has its own magazines, casings, shot/reload sound, reload time and ADS settings.

### Controls

- **LMB** — fire. Hold LMB for automatic fire with the PKM.
- **RMB** — hold to aim down sights (ADS).
- **LMB + RMB** — aimed shot.
- **R** — reload; partial reloads are allowed, using matching ammo from the inventory, including the offhand.
- **RMB on the workbench** — open the gun workbench.
- In ADS, the hotbar, crosshair and selected-item name are hidden, but the ammo HUD remains visible; an offhand shield does not block damage while aiming.
- Creative mode has infinite ammo, free reloads and no casings.

### Ammo, casings and bullets

The HUD shows `loaded / capacity` and total reserve `+N` (left for the main hand, right for the offhand). 90% of casings are recovered, 10% break; a full inventory drops the casing on the ground. Bullets travel at 6 blocks/tick with gun-specific damage and headshots, leave a short particle trail, start at the muzzle and fade in during their first ticks.

### Crafting

Vanilla crafting:

- **Gun workbench:** 4 iron ingots, 4 oak planks and 1 crafting table in the pattern `IPI / PCP / IPI`.
- **Iron gear:** 4 iron ingots around 1 iron nugget.

Gun workbench (10 recipes, 4 pages of 3 cards, 5 ingredient slots):

| Recipe | Ingredients | Result |
|---|---|---|
| M1911 | 4 iron ingots, 1 iron block, 2 iron gears | 1 M1911 |
| .45 ACP casings | 1 iron ingot, 1 iron nugget | 32 casings |
| .45 ACP rounds | 8 .45 ACP casings, 1 gunpowder | 8 rounds |
| Desert Eagle | 5 iron ingots, 1 iron block, 2 iron gears, 1 gunpowder, 2 redstone | 1 Desert Eagle |
| .50 AE casings | 1 iron ingot, 1 iron nugget | 16 casings |
| .50 AE rounds | 8 .50 AE casings, 1 gunpowder | 8 rounds |
| Belt feed mechanism | 2 iron ingots, 1 iron gear, 1 redstone | 1 mechanism |
| PKM | 10 iron ingots, 2 iron blocks, 2 belt feeds, 2 diamonds, 4 redstone | 1 PKM |
| 7.62×54mmR casings | 1 iron ingot, 1 iron nugget | 32 casings |
| 7.62×54mmR rounds | 16 casings, 1 gunpowder | 16 rounds |

Guns and ammunition are not crafted in the vanilla 3×3 grid.

### Installation and compatibility

1. Install **NeoForge 21.1.x** for Minecraft **1.21.1**.
2. Put `gugan-0.0.4.3-ALPHA.jar` into the `mods` folder.
3. The mod is required on both the client and the server.

Requires Minecraft 1.21.1, NeoForge 21.1.233 (21.1.x), Java 21.

### Languages, addons and license

Russian (`ru_ru`) and English (`en_us`). The experimental addon API v1 is in `com.gugan.api`; see `docs/ADDONS.md` and `ADDON_POLICY.md` in the source.

Code: MIT. Textures, models and icons: All Rights Reserved.

### Known limitations

No reload animation, recoil, cumulative spread, overheating, attachments or config file yet. The addon API is experimental until 1.0.0. Minecraft 1.21.1 only.
