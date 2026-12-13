# GuGan — иконка мода

Иконка в стиле референса: синий скруглённый фон, белый изометрический каркасный куб,
внутри — M1911 (модель из мода) и три патрона .45 ACP.

## Файлы

- `GuGan-icon-1024.png` — исходный размер.
- `GuGan-icon-512.png` — для Modrinth и `logoFile`.
- `GuGan-icon-128.png` — маленький превью.
- `blender_icon.py` — сцена Blender: модель 51 куб + текстура `gun.png`, пули, куб, свет.
- `compose_icon.py` — сборка фона, скруглений, тени и финальных PNG.
- `gugan_icon_raw.png` — рендер с прозрачным фоном.

## Как пересобрать

1. Скопировать `gun.png` в `C:/Users/user/gun_icon.png` и `model_v3.json` в
   `C:/Users/user/model_v3_icon.json`.
2. Запустить Blender:
   `blender --background --python blender_icon.py`
3. Запустить `python compose_icon.py` — он соберёт PNG.

В моде иконка лежит в `src/main/resources/logo.png` и подключена через
`logoFile = "logo.png"` в `neoforge.mods.toml`.
