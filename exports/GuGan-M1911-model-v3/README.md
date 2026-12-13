# GuGan M1911 — экспорт модели (v3, удлинённый затвор)

Дата: 2026-12-13. Версия мода: **0.0.2-PROTOTYPE**.

## Файлы

- `model_v3.json` — исходник для Blockbench (51 элемент, UV 0–32, текстура 32×32).
- `GunTXT_v3.png` — цветная текстура 32×32 для Blockbench.
- `m1911.json` — **готовая Java-модель для игры**: 49 кубов, затвор удлинён
  назад, задний прицел убран, UV 0–16.
- `gun.png` — текстура для ресурсов мода.
- `model_side_v3.png`, `model_before_after_v3.png` — превью.

## Как открыть в Blockbench

1. Открой `model_v3.json`.
2. В панели Textures нажми `library_add` и выбери `GunTXT_v3.png`.
3. Если модель белая — назначь текстуру вручную.

Blockbench может ругаться на путь `gugan:item/gun`: это ресурсный путь Minecraft,
а не локальный файл. В jar текстура уже подключена.

## Куда класть в мод

- `m1911.json` → `src/main/resources/assets/gugan/models/item/m1911.json`
- `gun.png` → `src/main/resources/assets/gugan/textures/item/gun.png`

В `m1911.json` элементы отцентрованы вокруг (8,8,8), `display` настроен под
первое/третье лицо и GUI. Не возвращай UV 0–32 в игровую модель: Minecraft
начнёт брать соседние блоки из атласа.
