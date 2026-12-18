# GuGan 0.0.4.3-ALPHA

[GitHub](https://github.com/Crexi993/GuGan)

**GuGan** — ранний оружейный мод для **Minecraft 1.21.1 / NeoForge 21.1.x**.
Добавляет три ствола — M1911, Desert Eagle и ПКМ (PKM), три калибра патронов,
гильзы, механизм подачи ленты, оружейный верстак, HUD боезапаса, звуки,
летящие пули и экспериментальный API для аддонов.

## Требования

| Компонент | Версия |
|---|---|
| Minecraft | 1.21.1 |
| NeoForge | 21.1.233 (подойдёт 21.1.x) |
| Java | 21 |

## Установка

1. Соберите мод или возьмите готовый `build/libs/gugan-0.0.4.3-ALPHA.jar`.
2. Положите jar в папку `mods` клиента и сервера с NeoForge 1.21.1.
3. Запустите игру: в креативе появится вкладка **GuGan**, а оружие и патроны
   можно изготовить на оружейном верстаке.

## Оружие

| Оружие | ID | Калибр | Урон | Интервал | Дальность | Хедшот | Магазин | Разброс: бедро / ADS | Перезарядка |
|---|---|---|---:|---:|---:|---:|---:|---:|---:|
| M1911 | `gugan:m1911` | .45 ACP | 7.0 | 12 тиков | 48 | ×1.5 | 7 | 2.0° / 0.25° | 20 тиков (≈1 с) |
| Desert Eagle | `gugan:desert_eagle` | .50 AE | 12.0 | 18 тиков | 56 | ×2.0 | 7 | 3.0° / 0.35° | 26 тиков (≈1.3 с) |
| ПКМ (PKM) | `gugan:machine_gun` | 7.62×54mmR | 5.0 | 3 тика | 64 | ×1.2 | 40 | 3.5° / 1.0° | 50 тиков (≈2.5 с) |

- M1911 и Desert Eagle — полуавтоматические: один выстрел на нажатие ЛКМ.
- PKM — автоматический: стреляет, пока удерживается ЛКМ; магазин на 40 патронов.
- У всего оружия нет прочности — оно не ломается.
- У каждого ствола свой магазин, калибр, звук выстрела, звук перезарядки и время
  перезарядки.
- Внутренний ID пулемёта — `machine_gun`, отображаемое имя — **ПКМ (PKM)**.

## Управление

- **ЛКМ** — выстрел. Для PKM — автоматический огонь, пока кнопка удерживается.
- **ПКМ** — удерживать прицеливание (ADS). Разброс сильно уменьшается, FOV
  сужается.
- **ЛКМ + ПКМ** — выстрел с прицеливанием.
- **R** — перезарядка. Можно зарядить меньше полного магазина, если патронов
  не хватает.
- Перезарядка идёт столько тиков, сколько указано для оружия; автоматической
  перезарядки нет.
- В креативе патроны не расходуются, перезарядка бесплатна, гильзы не
  выбрасываются.
- В прицеле скрываются хотбар, прицел и название выбранного предмета, но
  счётчик боезапаса остаётся видимым; щит в левой руке не блокирует урон,
  пока оружие наведено.

## Боезапас, гильзы и пули

- Патрон расходуется из внутреннего магазина оружия, а не напрямую из
  инвентаря. Пополнить магазин можно клавишей **R** из подходящих патронов в
  инвентаре, включая левую руку.
- HUD у хотбара показывает `заряжено / ёмкость` и общий запас `+N`; слева —
  если оружие в основной руке, справа — если в левой. Для M1911 это `7 / 7`,
  для Desert Eagle — `7 / 7`, для PKM — `40 / 40`.
- После выстрела возвращается **90% гильз**; остальные 10% ломаются. При
  полном инвентаре гильза падает на землю. В креативе гильзы не появляются.
- Пуля летит со скоростью **6 блоков/тик**, наносит урон с учётом хедшота
  своего оружия и оставляет короткий след из частиц.
- Пуля стартует у ствола и плавно проявляется в первые тики, чтобы не
  перекрывать обзор у камеры.

## Предметы

| Предмет | ID | Назначение |
|---|---|---|
| Пистолет M1911 | `gugan:m1911` | Оружие под .45 ACP |
| Desert Eagle | `gugan:desert_eagle` | Оружие под .50 AE |
| ПКМ (PKM) | `gugan:machine_gun` | Автоматическое оружие под 7.62×54mmR |
| Патроны .45 ACP | `gugan:acp_45` | Боеприпасы M1911 |
| Гильза .45 ACP | `gugan:casing` | Возврат/переработка патронов .45 ACP |
| Патроны .50 AE | `gugan:ammo_50ae` | Боеприпасы Desert Eagle |
| Гильза .50 AE | `gugan:casing_50ae` | Возврат/переработка патронов .50 AE |
| Патроны 7.62×54mmR | `gugan:ammo_762x54` | Боеприпасы PKM |
| Гильза 7.62×54mmR | `gugan:casing_762x54` | Возврат/переработка патронов 7.62×54mmR |
| Механизм подачи ленты | `gugan:belt_feed` | Компонент крафта PKM |
| Железная шестерёнка | `gugan:iron_gear` | Компонент крафта оружия и ленты |
| Оружейный верстак | `gugan:gun_workbench` | Блок для всех рецептов оружия и боеприпасов |

Патроны и гильзы стакаются до 64 штук; компоненты и оружейный верстак имеют
обычный стак. Оружие занимает по одному предмету в стаке.

## Крафты

### Обычный верстак

**Оружейный верстак** — 4 железных слитка, 4 дубовые доски и 1 верстак:

```
I P I
P C P
I P I
```

`I` — железный слиток, `P` — дубовые доски, `C` — обычный верстак.

**Железная шестерёнка** — 4 железных слитка крестом и 1 железный самородок в центре:

```
  I
I N I
  I
```

`I` — железный слиток, `N` — железный самородок.

### Оружейный верстак

Открывается правым кликом по верстаку. Он занимает два блока, а интерфейс
состоит из 10 рецептов на 4 страницах (по 3 карточки на страницу), без сетки
3×3. На каждой карточке есть название, ингредиенты и результат; страницы
переключаются стрелками `<` и `>`.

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
Старые рецепты из 0.0.1–0.0.3 заменены этой системой.

## Звуки

У каждого оружия свои звуки выстрела и перезарядки:

- `gugan:m1911_shot`, `gugan:m1911_reload`;
- `gugan:deagle_shot`, `gugan:deagle_reload`;
- `gugan:machine_gun_shot`, `gugan:machine_gun_reload`.

Источники и лицензии — в [docs/SOUND-CREDITS.md](docs/SOUND-CREDITS.md).

## Языки

В моде два языка интерфейса: **русский** (`ru_ru`) и **английский** (`en_us`).
Локализованы названия предметов, подсказки, HUD, рецепты, сообщения и
подзаголовки звуков. Названия оружия в интерфейсе, например Desert Eagle,
остаются узнаваемыми в обоих языках.

## Сборка

```powershell
.\gradlew.bat build
```

Готовый jar: `build/libs/gugan-0.0.4.3-ALPHA.jar`.
В окружении с заранее скачанными зависимостями также работает:

```powershell
.\gradlew.bat build --offline
```

## Ресурсы

Все ресурсы лежат в `src/main/resources/assets/gugan/`:

| Что | Файл(ы) |
|---|---|
| M1911 (49 кубов, обновлённый сине-стальной стиль) | `models/item/m1911.json`, `textures/item/gun_recolored.png` |
| Desert Eagle (102 куба, recolored-стиль) | `models/item/desert_eagle.json`, `textures/item/deagle_metal.png`, `deagle_dark.png`, `deagle_grip.png`, `deagle_brass.png` |
| ПКМ (155 видимых элементов, 6 текстур) | `models/item/machine_gun.json`, `textures/item/machine_gun_*.png` |
| Пуля | `textures/entity/bullet.png`, модель `com.gugan.client.BulletModel` |
| Иконки патронов, гильз и деталей | `models/item/*.json`, `textures/item/*.png` |
| Звуки | `sounds/*.ogg`, `sounds.json` |

В игровых item-моделях UV приведены к диапазону **0–16**. Если вернуть UV
0–32 у 32×32-атласа, Minecraft начнёт брать соседние области текстуры.
Модели на кубах не содержат недопустимых углов поворота — только разрешённые
Minecraft значения.

## Аддоны и лицензия

- Код — **MIT**: [LICENSE](LICENSE).
- Текстуры, модели и иконки — **All Rights Reserved**: [LICENSE-ASSETS](LICENSE-ASSETS).
- Правила аддонов: [ADDON_POLICY.md](ADDON_POLICY.md).
- API и пример: [docs/ADDONS.md](docs/ADDONS.md).
- API версии 1, экспериментальный до 1.0.0.

## Структура кода

```
com.gugan
├── GuGan.java                  точка входа, регистрация
├── api/                        публичный API и события
├── block/                      оружейный верстак (2 блока)
├── client/                     HUD, клавиши, экран верстака, рендер пули, /ads
├── entity/BulletEntity.java    полёт, коллизии, урон, хедшот, NBT
├── event/                      игровые события (в т.ч. щит в ADS)
├── item/                       GunItem, M1911, Desert Eagle, PKM, GunStats
├── menu/                       меню и рецепты оружейного верстака
├── network/                    стрельба, R-перезарядка, крафт, payload
└── registry/                   предметы, блоки, сущности, компоненты, звуки
```

## Отладочные команды ADS

Для точной настройки положения оружия в прицеле добавлены клиентские команды
`/ads`: `/ads on`, `/ads off`, `/ads left|right|up|down [шаги]`,
`/ads x|y|dx|dy <значение>`, `/ads move|set <x> <y>`,
`/ads pitch|yaw|roll <градусы>`, `/ads rot|rmove ...`, `/ads undo`,
`/ads reset`, `/ads where`, `/ads copy`. Команды работают локально на клиенте
и предназначены для настройки, а не для обычной игры.

## Ограничения прототипа

- Нет анимации перезарядки, отдачи и накопления разброса от очереди.
- Нет перегрева и обвесов — они запланированы на 0.0.5.
- Конфиг пока не вынесен в файл.
- API экспериментальный и может меняться до 1.0.0.
- Поддерживается только Minecraft 1.21.1.

Версия: **0.0.4.3-ALPHA**.

---

## English

**GuGan** is an early weapon mod for **Minecraft 1.21.1 / NeoForge 21.1.x**.
It adds three guns (M1911, Desert Eagle and the PKM machine gun), three
calibers, casings, a belt-feed mechanism, a gun workbench, an ammo HUD, custom
sounds, travelling bullets and an experimental addon API.

### Requirements

- Minecraft 1.21.1
- NeoForge 21.1.233 (21.1.x)
- Java 21

### Installation

1. Build the mod or use `build/libs/gugan-0.0.4.3-ALPHA.jar`.
2. Put the jar into the `mods` folder on both client and server.
3. A **GuGan** creative tab will appear; guns and ammunition are crafted at the
   gun workbench.

### Weapons

| Weapon | ID | Caliber | Damage | Interval | Range | Headshot | Magazine | Hip / ADS spread | Reload |
|---|---|---|---:|---:|---:|---:|---:|---:|---:|
| M1911 | `gugan:m1911` | .45 ACP | 7.0 | 12 ticks | 48 | ×1.5 | 7 | 2.0° / 0.25° | 20 ticks (≈1 s) |
| Desert Eagle | `gugan:desert_eagle` | .50 AE | 12.0 | 18 ticks | 56 | ×2.0 | 7 | 3.0° / 0.35° | 26 ticks (≈1.3 s) |
| PKM | `gugan:machine_gun` | 7.62×54mmR | 5.0 | 3 ticks | 64 | ×1.2 | 40 | 3.5° / 1.0° | 50 ticks (≈2.5 s) |

- M1911 and Desert Eagle are semi-automatic; PKM is full-auto while LMB is held.
- Guns have no durability and use an internal magazine.
- Each gun has its own ammo type, casing, shot/reload sound and reload time.

### Controls

- **LMB** — fire. For PKM, hold LMB for automatic fire.
- **RMB** — hold to aim down sights (ADS): tighter spread and narrower FOV.
- **LMB + RMB** — aimed shot.
- **R** — reload; partial reloads are allowed, and reloading uses matching ammo
  from the inventory, including the offhand.
- Creative mode: infinite ammo, free reloads, no casings.
- While aiming, the hotbar, crosshair and selected-item name are hidden, but the
  ammo HUD stays visible; an offhand shield does not block damage while aiming.

### Ammo, casings and bullets

- The HUD shows `loaded / capacity` and total reserve `+N`; left for the main
  hand, right for the offhand.
- 90% of casings are recovered, 10% break; if the inventory is full the casing
  drops on the ground.
- Bullets travel at 6 blocks/tick, deal gun-specific damage/headshots, leave a
  short particle trail, start at the muzzle and fade in during their first ticks
  so they do not block the view.

### Items

| Item | ID |
|---|---|
| M1911 | `gugan:m1911` |
| Desert Eagle | `gugan:desert_eagle` |
| PKM | `gugan:machine_gun` |
| .45 ACP rounds / casing | `gugan:acp_45` / `gugan:casing` |
| .50 AE rounds / casing | `gugan:ammo_50ae` / `gugan:casing_50ae` |
| 7.62×54mmR rounds / casing | `gugan:ammo_762x54` / `gugan:casing_762x54` |
| Belt feed mechanism | `gugan:belt_feed` |
| Iron gear | `gugan:iron_gear` |
| Gun workbench | `gugan:gun_workbench` |

### Crafting

Vanilla crafting:

- **Gun workbench:** 4 iron ingots, 4 oak planks, 1 crafting table in the
  pattern `IPI / PCP / IPI` (`I` iron ingot, `P` oak planks, `C` crafting table).
- **Iron gear:** 4 iron ingots around 1 iron nugget.

Gun workbench recipes (10 recipes, 3 cards per page, 4 pages, 5 ingredient slots):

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

Guns and ammunition are **not** crafted in the vanilla 3×3 grid.

### Sounds

Each gun has its own shot and reload sound (`m1911_*`, `deagle_*`,
`machine_gun_*`). Sources and licenses: [docs/SOUND-CREDITS.md](docs/SOUND-CREDITS.md).

### Languages

Russian (`ru_ru`) and English (`en_us`): item names, tooltips, HUD, recipes,
messages and sound subtitles.

### Build

```powershell
.\gradlew.bat build
```

Jar: `build/libs/gugan-0.0.4.3-ALPHA.jar`.

### Addons and license

- Code: MIT — [LICENSE](LICENSE).
- Textures, models and icons: All Rights Reserved — [LICENSE-ASSETS](LICENSE-ASSETS).
- Addon policy: [ADDON_POLICY.md](ADDON_POLICY.md); API and example:
  [docs/ADDONS.md](docs/ADDONS.md) (experimental API v1).

### Prototype limitations

No reload animation, recoil, cumulative spread or overheating yet; no attachments
or config file yet. The addon API is experimental until 1.0.0. Minecraft 1.21.1
only.

Version: **0.0.4.3-ALPHA**.
