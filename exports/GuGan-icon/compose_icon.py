"""Composite the Blender render into the final rounded blue GuGan icon."""
from pathlib import Path
from PIL import Image, ImageDraw, ImageFilter

ROOT = Path(__file__).resolve().parents[1]
RAW = ROOT / "gugan_icon_raw.png"
OUT_1024 = ROOT / "exports/GuGan-icon-1024.png"
OUT_512 = ROOT / "exports/GuGan-icon-512.png"
OUT_128 = ROOT / "exports/GuGan-icon-128.png"
LOGO = ROOT / "src/main/resources/logo.png"

S = 1024
raw = Image.open(RAW).convert("RGBA")

# Vertical blue gradient.
bg = Image.new("RGBA", (S, S), (0, 0, 0, 0))
grad = Image.new("RGBA", (S, S))
px = grad.load()
top = (78, 166, 255)
bottom = (24, 91, 212)
for y in range(S):
    t = y / (S - 1)
    color = tuple(int(top[i] + (bottom[i] - top[i]) * t) for i in range(3))
    for x in range(S):
        px[x, y] = (*color, 255)

# Soft top-left highlight.
light = Image.new("RGBA", (S, S), (0, 0, 0, 0))
ld = ImageDraw.Draw(light)
for r in range(700, 0, -8):
    a = int(26 * (1 - r / 700))
    ld.ellipse([300 - r // 2, 240 - r // 2, 300 + r // 2, 240 + r // 2], fill=(255, 255, 255, a))
grad.alpha_composite(light)

# Rounded-square mask.
mask = Image.new("L", (S, S), 0)
md = ImageDraw.Draw(mask)
md.rounded_rectangle([0, 0, S - 1, S - 1], radius=190, fill=255)
bg.paste(grad, (0, 0), mask)

# Soft shadow beneath the object.
shadow = Image.new("RGBA", (S, S), (0, 0, 0, 0))
sd = ImageDraw.Draw(shadow)
sd.ellipse([270, 700, 760, 820], fill=(5, 32, 78, 80))
shadow = shadow.filter(ImageFilter.GaussianBlur(48))
bg.alpha_composite(shadow)

# Object render.
bg.alpha_composite(raw)

# Subtle inner border.
border = Image.new("RGBA", (S, S), (0, 0, 0, 0))
bd = ImageDraw.Draw(border)
bd.rounded_rectangle([10, 10, S - 11, S - 11], radius=182, outline=(255, 255, 255, 40), width=2)
bg.alpha_composite(border)

OUT_1024.parent.mkdir(parents=True, exist_ok=True)
bg.save(OUT_1024)
bg.resize((512, 512), Image.LANCZOS).save(OUT_512)
bg.resize((128, 128), Image.LANCZOS).save(OUT_128)
bg.resize((512, 512), Image.LANCZOS).save(LOGO)

print("saved", OUT_1024, OUT_512, OUT_128, LOGO)
