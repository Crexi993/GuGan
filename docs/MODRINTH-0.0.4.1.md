# GuGan 0.0.4.1-ALPHA

Hotfix для **GuGan 0.0.4-ALPHA** для Minecraft 1.21.1 / NeoForge.

## Исправлено

- **Оружейный верстак:** после крафта ресурсы списывались на сервере, но в открытом интерфейсе их количество иногда оставалось старым. Помогало только перемещение предмета или повторное открытие экрана.
- Теперь после каждого крафта сервер сразу отправляет клиенту **полное состояние инвентаря**. Слитки, самородки, гильзы, порох и остальные ингредиенты исчезают из GUI верстака без задержки и без лишних действий.

Игровые механики, баланс и остальные функции 0.0.4-ALPHA не менялись.

## Установка

1. NeoForge 21.1.x для Minecraft 1.21.1.
2. Положить `gugan-0.0.4.1-ALPHA.jar` в `mods`.
3. Мод нужен на клиенте и сервере.

---

## English

Hotfix for **GuGan 0.0.4-ALPHA** for Minecraft 1.21.1 / NeoForge.

### Fixed

- **Gun workbench:** after crafting, ingredients were consumed on the server, but their counts could remain stale in the open GUI until an item was moved or the screen was reopened.
- The server now sends the **complete inventory state** immediately after every craft. Iron ingots, nuggets, casings, gunpowder and other ingredients disappear from the workbench GUI right away.

No gameplay, balance or other 0.0.4-ALPHA features were changed.

### Installation

1. NeoForge 21.1.x for Minecraft 1.21.1.
2. Put `gugan-0.0.4.1-ALPHA.jar` into the `mods` folder.
3. The mod is required on both client and server.
