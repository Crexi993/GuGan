# GuGan — пули и патроны (v1)

Дата: 2026-12-13.

## Файлы

- `bullet.png` — финальная текстура летящей пули 32×32 (латунь/медь/капсюль).
- `PatronTXT_v2.png` — исходник текстуры пули.
- `BulletModel.java` — модель пули: гильза, рант, капсюль, канавка, ступенчатая медная пуля.
- `BulletRenderer.java` — рендер, ориентация по скорости, без лишнего масштаба.
- `acp_45.png` — иконка патронов в инвентаре 32×32 с надписью «.45».
- `ACP45TXT.png` — исходник иконки патронов.
- `bullet_model_preview.png` — превью модели пули.
- `acp_45_v2_sheet.png` — превью иконки патронов.

## Куда класть в мод

- `bullet.png` → `src/main/resources/assets/gugan/textures/entity/bullet.png`
- `acp_45.png` → `src/main/resources/assets/gugan/textures/item/acp_45.png`
- `BulletModel.java` → `src/main/java/com/gugan/client/BulletModel.java`
- `BulletRenderer.java` → `src/main/java/com/gugan/client/BulletRenderer.java`

Модель пули строится в коде (`LayerDefinition`, 32×32), поэтому отдельного JSON
для неё нет. Старая текстура пули сохранена в проекте как `.tools/bullet_texture_old.png`.
