# GuGan

**GuGan** — небольшой прототип оружейного мода для **Minecraft 1.21.1 / NeoForge**.
Добавляет пистолет M1911, патроны .45 ACP и железную шестерёнку для крафта.

> Это ранний прототип. Модели, баланс и API могут меняться до версии 1.0.0.

## Что уже есть

- **Пистолет M1911** — самозарядный, с внутренним магазином на **7 патронов**.
- **Патроны .45 ACP** — лежат в инвентаре, заряжаются прямо в пистолет.
- **Перезарядка на R** — около 1 секунды, можно зарядить меньше 7 патронов.
- **Компактный HUD** — только текст `7 / 7` и `+65` у хотбара.
  Слева, если пистолет в правой руке; справа, если в левой.
- **Летящая пуля** — настоящий снаряд с уроном и хедшотом ×1.5.
- **Без прочности** — пистолет не ломается.
- **Три крафта** и отдельная вкладка **GuGan** в креативе.
- **Русский и английский** языки.
- **Публичный API** для аддонов (экспериментальный).

## Управление

| Действие | Клавиша |
|---|---|
| Выстрел | ПКМ |
| Перезарядка | R |
| Открыть инвентарь | E |

В креативе патроны не тратятся, а R заряжает пистолет бесплатно.

## Крафты

### Пистолет M1911

```
I I G
. . B
. . .
```

- `I` — железный слиток;
- `G` — железная шестерёнка;
- `B` — железный блок.

### Патроны .45 ACP — 16 штук

Бесформенный крафт: **железный самородок + железный слиток**.

### Железная шестерёнка

```
. I .
I N I
. I .
```

- `I` — железный слиток;
- `N` — железный самородок.

## Установка

1. Установите **NeoForge 21.1.x** для Minecraft **1.21.1**.
2. Положите `gugan-<версия>.jar` в папку `mods`.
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

Базовый класс оружия — `GunItem`, параметры — `GunStats`.
API версии 1 экспериментальный до 1.0.0.

## Лицензия

- **Код** — MIT.
- **Текстуры, модели и иконки** — All Rights Reserved.
- Аддоны можно делать без разрешения, но нельзя переиспользовать ассеты GuGan.

Подробности — в файлах `LICENSE`, `LICENSE-ASSETS` и `ADDON_POLICY.md` в исходниках.

## История версий

### 0.0.2-PROTOTYPE

- Внутренний магазин на 7 патронов.
- Перезарядка R, HUD, отсутствие прочности.
- Пуля ускорена до 6 блоков/тик.
- Удлинён затвор, убрана щель сзади, исправлены UV (0–16).
- Крупнее иконка в инвентаре.
- API и лицензии.

### 0.0.1-PROTOTYPE

- Первый прототип: M1911, патроны .45 ACP, шестерёнка.
- Три крафта, вкладка GuGan, летящая пуля.
- Патроны расходовались из инвентаря, у пистолета была прочность.

## English

GuGan is an early weapon mod prototype for **Minecraft 1.21.1 / NeoForge**.
It adds the M1911 pistol, .45 ACP rounds and an iron gear.

### Features

- M1911 with a **7-round internal magazine**.
- .45 ACP rounds are loaded directly into the pistol.
- Press **R** to reload (about 1 second, partial reloads allowed).
- Compact HUD with `7 / 7` and `+65` above the hotbar:
  left for the main hand, right for the offhand.
- Flying bullets with damage and **1.5x headshots**.
- **No durability** — the pistol never breaks.
- Three crafting recipes and a **GuGan** creative tab.
- English and Russian localization.
- Experimental addon API.

### Controls

- **Right click** — shoot.
- **R** — reload.
- Creative mode does not consume ammo.

### Crafting

- **M1911:** two iron ingots, one iron gear, one iron block.
- **.45 ACP rounds:** iron nugget + iron ingot = 16 rounds.
- **Iron gear:** iron ingots around an iron nugget.

### Installation

1. Install NeoForge 21.1.x for Minecraft 1.21.1.
2. Put the jar into the `mods` folder.
3. The mod is required on both the client and the server.

### License

- **Code:** MIT.
- **Textures, models and icons:** All Rights Reserved.

### Status

Early prototype. Balance, models and API may change before 1.0.0.

