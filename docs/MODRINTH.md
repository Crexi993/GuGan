# GuGan

**GuGan** — ранний оружейный мод для **Minecraft 1.21.1 / NeoForge**. Добавляет огнестрельное оружие, патроны разных калибров, гильзы, оружейный верстак, прицеливание, HUD боезапаса, звуки и летящие пули.

> Ранний прототип. Модели, баланс и API могут меняться до стабильного релиза.

## Что внутри

- **Огнестрельное оружие** разных типов: самозарядные пистолеты и автоматическое оружие.
- **Внутренние магазины:** у каждого ствола своя ёмкость, калибр, скорострельность и время перезарядки.
- **Прицеливание:** можно стрелять от бедра или удерживать прицел для более точной стрельбы.
- **Боеприпасы и гильзы:** оружие использует свои патроны, а после выстрела часть гильз возвращается в инвентарь.
- **Оружейный верстак:** отдельный интерфейс для изготовления оружия, патронов, гильз и комплектующих.
- **HUD боезапаса:** показывает заряженные патроны и общий запас у хотбара.
- **Звуки и эффекты:** у оружия свои звуки выстрела и перезарядки, летящие пули и следы выстрелов.
- **Русский и английский языки.**
- **Экспериментальный API** для аддонов.

## Управление

- **ЛКМ** — выстрел; для автоматического оружия — огонь при удержании.
- **ПКМ** — удерживать прицеливание.
- **R** — перезарядка; можно зарядить магазин частично.
- **ПКМ по оружейному верстаку** — открыть его интерфейс.

В креативе патроны не расходуются. В прицеле часть стандартного HUD скрывается, но счётчик боезапаса остаётся видимым.

## Крафт

Оружие, патроны, гильзы и часть комплектующих создаются на **оружейном верстаке**. Сам верстак и базовые детали крафтятся на обычном верстаке.

## Установка

1. Установите **NeoForge** для нужной версии Minecraft.
2. Положите jar мода в папку `mods`.
3. Мод нужен и на клиенте, и на сервере.

Актуальные требования к версии Minecraft, NeoForge и Java смотрите в описании конкретного релиза.

## Лицензия

- **Код** — MIT.
- **Текстуры, модели и иконки** — All Rights Reserved.
- Аддоны можно делать без разрешения, но нельзя переиспользовать ассеты GuGan.

Подробности — в файлах `LICENSE`, `LICENSE-ASSETS` и `ADDON_POLICY.md` в исходниках.

## Для аддонов

В моде есть экспериментальный API версии 1: события выстрела, перезарядки и попадания пули, а также базовые классы оружия и его параметров. Пример и правила — в `docs/ADDONS.md` и `ADDON_POLICY.md` в исходниках.

## Статус

Ранняя альфа. Механики, баланс, модели и API могут меняться. Подробный список изменений есть в описании каждой версии.

---

## English

**GuGan** is an early firearm mod for **Minecraft 1.21.1 / NeoForge**. It adds guns, ammunition in several calibers, casings, a gun workbench, aiming, an ammo HUD, weapon sounds and travelling bullets.

> Early prototype. Models, balance and API may change before a stable release.

### What's inside

- **Firearms** of several kinds: semi-automatic pistols and automatic weapons.
- **Internal magazines:** each gun has its own capacity, caliber, fire rate and reload time.
- **Aiming:** fire from the hip or hold aim for more accurate shots.
- **Ammunition and casings:** guns use their own ammo, and some fired casings are recovered into the inventory.
- **Gun workbench:** a dedicated interface for crafting guns, ammunition, casings and components.
- **Ammo HUD:** shows loaded rounds and total reserve near the hotbar.
- **Sounds and effects:** gun-specific shot and reload sounds, flying bullets and shot effects.
- **English and Russian** localization.
- **Experimental addon API.**

### Controls

- **LMB** — fire; for automatic weapons, hold to shoot.
- **RMB** — hold to aim.
- **R** — reload; partial reloads are allowed.
- **RMB on the gun workbench** — open its interface.

Creative mode does not consume ammunition. Part of the standard HUD is hidden while aiming, but the ammo counter stays visible.

### Crafting

Guns, ammunition, casings and some components are crafted at the **gun workbench**. The workbench itself and basic parts are crafted at a regular crafting table.

### Installation

1. Install **NeoForge** for the required Minecraft version.
2. Put the mod jar into the `mods` folder.
3. The mod is required on both client and server.

See the specific release page for current Minecraft, NeoForge and Java requirements.

### License

- **Code:** MIT.
- **Textures, models and icons:** All Rights Reserved.
- Addons are allowed, but GuGan assets may not be reused.

Details are in `LICENSE`, `LICENSE-ASSETS` and `ADDON_POLICY.md` in the source repository.

### Addons

The experimental API v1 provides events for firing, reloading and bullet hits, plus base classes for guns and their stats. See `docs/ADDONS.md` and `ADDON_POLICY.md` in the source.

### Status

Early alpha. Mechanics, balance, models and API may change. Detailed changes are listed on each version page.
