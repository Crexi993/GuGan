"""Blender 5.3 scene for the GuGan mod icon.

Run from Blender's Python Console:
exec(open(r'C:/Users/user/gugan_icon.py', encoding='utf-8').read())
"""
import bpy
import json
import math
from mathutils import Vector

MODEL = r"C:/Users/user/model_v3_icon.json"
TEXTURE = r"C:/Users/user/gun_icon.png"
RAW = r"//gugan_icon_raw.png"

# ---------------------------------------------------------------------------
# Clean scene
# ---------------------------------------------------------------------------
bpy.ops.object.select_all(action="SELECT")
bpy.ops.object.delete(use_global=False)
for block in (bpy.data.meshes, bpy.data.materials, bpy.data.cameras, bpy.data.lights):
    for item in list(block):
        if item.users == 0:
            block.remove(item)

scene = bpy.context.scene
scene.render.engine = "CYCLES"
scene.cycles.device = "CPU"
scene.cycles.samples = 48
scene.cycles.use_denoising = True
scene.render.resolution_x = 1024
scene.render.resolution_y = 1024
scene.render.resolution_percentage = 100
scene.render.film_transparent = True
scene.render.image_settings.file_format = "PNG"
scene.render.image_settings.color_mode = "RGBA"
scene.view_settings.view_transform = "Standard"
scene.view_settings.exposure = 0.35


# ---------------------------------------------------------------------------
# Materials
# ---------------------------------------------------------------------------
def material(name, color, metallic=0.0, roughness=0.5):
    mat = bpy.data.materials.new(name)
    mat.use_nodes = True
    bsdf = mat.node_tree.nodes.get("Principled BSDF")
    bsdf.inputs["Base Color"].default_value = (*color, 1.0)
    bsdf.inputs["Metallic"].default_value = metallic
    bsdf.inputs["Roughness"].default_value = roughness
    return mat


def emission_material(name, color, strength=4.0):
    mat = bpy.data.materials.new(name)
    mat.use_nodes = True
    nodes = mat.node_tree.nodes
    nodes.clear()
    output = nodes.new("ShaderNodeOutputMaterial")
    emission = nodes.new("ShaderNodeEmission")
    emission.inputs["Color"].default_value = (*color, 1.0)
    emission.inputs["Strength"].default_value = strength
    mat.node_tree.links.new(emission.outputs[0], output.inputs["Surface"])
    return mat


STEEL = material("Steel", (0.16, 0.18, 0.21), metallic=0.85, roughness=0.32)
STEEL_LIGHT = material("SteelLight", (0.52, 0.57, 0.63), metallic=0.9, roughness=0.24)
STEEL_DARK = material("SteelDark", (0.09, 0.10, 0.12), metallic=0.8, roughness=0.38)
BLACK = material("Black", (0.025, 0.028, 0.034), metallic=0.4, roughness=0.42)
GRIP = material("Walnut", (0.30, 0.16, 0.07), metallic=0.0, roughness=0.55)
BRASS = material("Brass", (0.70, 0.42, 0.09), metallic=0.95, roughness=0.25)
COPPER = material("Copper", (0.55, 0.19, 0.06), metallic=0.9, roughness=0.28)
SILVER = material("Silver", (0.72, 0.76, 0.82), metallic=0.95, roughness=0.18)
WHITE = emission_material("WhiteLines", (1.0, 1.0, 1.0), 7.0)

# The pistol uses the actual 32x32 in-game texture.
GUN_IMAGE = bpy.data.images.load(TEXTURE, check_existing=True)
GUN_IMAGE.colorspace_settings.name = "sRGB"
GUN_MAT = bpy.data.materials.new("GunTexture")
GUN_MAT.use_nodes = True
gun_nodes = GUN_MAT.node_tree.nodes
gun_links = GUN_MAT.node_tree.links
gun_bsdf = gun_nodes.get("Principled BSDF")
gun_tex = gun_nodes.new("ShaderNodeTexImage")
gun_tex.image = GUN_IMAGE
gun_tex.interpolation = "Closest"
gun_bsdf.inputs["Metallic"].default_value = 0.25
gun_bsdf.inputs["Roughness"].default_value = 0.55
gun_links.new(gun_tex.outputs["Color"], gun_bsdf.inputs["Base Color"])


# ---------------------------------------------------------------------------
# Helpers
# ---------------------------------------------------------------------------
def add_box(center, size, mat, bevel=0.007):
    bpy.ops.mesh.primitive_cube_add(size=1.0, location=center)
    obj = bpy.context.active_object
    obj.scale = size
    bpy.ops.object.transform_apply(location=False, rotation=False, scale=True)
    obj.data.materials.append(mat)
    width = min(bevel, min(size) * 0.18)
    if width > 0.0005:
        mod = obj.modifiers.new("soft edges", "BEVEL")
        mod.width = width
        mod.segments = 2
    return obj


def add_cylinder(center, radius, depth, mat, vertices=20):
    bpy.ops.mesh.primitive_cylinder_add(vertices=vertices, radius=radius, depth=depth, location=center)
    obj = bpy.context.active_object
    obj.data.materials.append(mat)
    bpy.ops.object.shade_smooth()
    mod = obj.modifiers.new("edge", "BEVEL")
    mod.width = 0.006
    mod.segments = 2
    return obj


def add_cone(center, radius1, radius2, depth, mat, vertices=20):
    bpy.ops.mesh.primitive_cone_add(vertices=vertices, radius1=radius1, radius2=radius2, depth=depth, location=center)
    obj = bpy.context.active_object
    obj.data.materials.append(mat)
    bpy.ops.object.shade_smooth()
    return obj


def add_rod(p1, p2, radius, mat):
    p1 = Vector(p1)
    p2 = Vector(p2)
    direction = p2 - p1
    length = direction.length
    midpoint = (p1 + p2) / 2.0
    bpy.ops.mesh.primitive_cylinder_add(vertices=12, radius=radius, depth=length, location=midpoint)
    obj = bpy.context.active_object
    obj.rotation_euler = direction.to_track_quat("Z", "Y").to_euler()
    obj.data.materials.append(mat)
    bpy.ops.object.shade_smooth()
    return obj


def pistol_material(name):
    n = name.lower()
    if "grip_panel" in n:
        return GRIP
    if "grip_screw" in n:
        return BRASS
    if "top_rib" in n or "bevel" in n:
        return STEEL_LIGHT
    if "muzzle_bushing" in n:
        return SILVER
    if any(k in n for k in (
        "hammer", "trigger", "sight", "ejection", "extractor",
        "muzzle_hole", "recoil", "checker", "primer",
    )):
        return BLACK
    if "grip" in n or "backstrap" in n:
        return STEEL_DARK
    return STEEL


def add_textured_box(element, center, size):
    """Box with the same per-face UVs as the Minecraft Java model."""
    import bmesh

    dx, dy, dz = size
    x0, x1 = -dx / 2, dx / 2
    y0, y1 = -dy / 2, dy / 2
    z0, z1 = -dz / 2, dz / 2
    verts = [
        (x0, y0, z0), (x1, y0, z0), (x1, y1, z0), (x0, y1, z0),
        (x0, y0, z1), (x1, y0, z1), (x1, y1, z1), (x0, y1, z1),
    ]
    faces = [
        [0, 4, 5, 1],  # down (-Z)
        [4, 5, 6, 7],  # up (+Z)
        [0, 1, 5, 4],  # north (-Y)
        [7, 6, 2, 3],  # south (+Y)
        [0, 4, 7, 3],  # west (-X)
        [1, 2, 6, 5],  # east (+X)
    ]
    directions = ["down", "up", "north", "south", "west", "east"]

    mesh = bpy.data.meshes.new("gun_box")
    mesh.from_pydata(verts, [], faces)
    mesh.update()

    bm = bmesh.new()
    bm.from_mesh(mesh)
    bmesh.ops.recalc_face_normals(bm, faces=bm.faces)
    bm.to_mesh(mesh)
    bm.free()

    uv_layer = mesh.uv_layers.new(name="UVMap")
    for poly, direction in zip(mesh.polygons, directions):
        u1, v1, u2, v2 = element["faces"][direction]["uv"]
        u1, u2 = u1 / 32.0, u2 / 32.0
        v1, v2 = 1.0 - v1 / 32.0, 1.0 - v2 / 32.0
        coords = [(u1, v1), (u2, v1), (u2, v2), (u1, v2)]
        for loop_index, uv in zip(poly.loop_indices, coords):
            uv_layer.data[loop_index].uv = uv

    obj = bpy.data.objects.new("gun_box", mesh)
    bpy.context.collection.objects.link(obj)
    obj.location = center
    obj.rotation_euler[2] = ROT
    obj.data.materials.append(GUN_MAT)
    return obj


# ---------------------------------------------------------------------------
# Pistol from the final Java model
# ---------------------------------------------------------------------------
with open(MODEL, "r", encoding="utf-8") as fh:
    model = json.load(fh)

elements = model["elements"]
xs = [v for e in elements for v in (e["from"][0], e["to"][0])]
ys = [v for e in elements for v in (e["from"][1], e["to"][1])]
zs = [v for e in elements for v in (e["from"][2], e["to"][2])]
cx0 = (min(xs) + max(xs)) / 2.0
cy0 = (min(ys) + max(ys)) / 2.0
cz0 = (min(zs) + max(zs)) / 2.0
SCALE = 0.66
ROT = math.radians(-22.0)
Z_BASE = 0.05


def to_world(mc):
    x = (mc[0] - cx0) * SCALE
    y = -(mc[2] - cz0) * SCALE
    z = (mc[1] - cy0) * SCALE + Z_BASE
    # Rotate around Z for a more dynamic angle.
    xr = x * math.cos(ROT) - y * math.sin(ROT)
    yr = x * math.sin(ROT) + y * math.cos(ROT)
    return (xr, yr, z)


for element in elements:
    x0, y0, z0 = element["from"]
    x1, y1, z1 = element["to"]
    center = to_world(((x0 + x1) / 2, (y0 + y1) / 2, (z0 + z1) / 2))
    size = ((x1 - x0) * SCALE, (z1 - z0) * SCALE, (y1 - y0) * SCALE)
    add_textured_box(element, center, size)


# ---------------------------------------------------------------------------
# Three .45 ACP cartridges lying next to the pistol
# ---------------------------------------------------------------------------
def cartridge(location, angle, scale=0.9):
    root = bpy.data.objects.new("Cartridge", None)
    bpy.context.collection.objects.link(root)
    root.location = location
    root.rotation_euler = (math.radians(90), 0, angle)
    root.scale = (scale, scale, scale)

    case = add_cylinder((0, 0, 0), 0.105, 0.62, BRASS, vertices=20)
    rim = add_cylinder((0, 0, -0.33), 0.125, 0.06, BRASS, vertices=20)
    primer = add_cylinder((0, 0, -0.37), 0.055, 0.02, BLACK, vertices=16)
    tip = add_cone((0, 0, 0.42), 0.105, 0.025, 0.22, COPPER, vertices=20)
    for obj in (case, rim, primer, tip):
        obj.parent = root
        obj.location = (0, 0, obj.location.z)
    return root


cartridge((1.45, -1.25, 0.28), math.radians(15), 1.2)
cartridge((1.95, -0.65, 0.28), math.radians(-18), 1.15)
cartridge((1.05, -1.65, 0.28), math.radians(65), 1.05)

# ---------------------------------------------------------------------------
# White isometric wireframe cube
# ---------------------------------------------------------------------------
CUBE_CENTER = Vector((0.0, 0.0, 1.15))
HALF = 2.6
CUBE_ROT = math.radians(18.0)
grid = []
for sx in (-1, 1):
    for sy in (-1, 1):
        for sz in (-1, 1):
            x = sx * HALF
            y = sy * HALF
            xr = x * math.cos(CUBE_ROT) - y * math.sin(CUBE_ROT)
            yr = x * math.sin(CUBE_ROT) + y * math.cos(CUBE_ROT)
            grid.append(((sx, sy, sz), CUBE_CENTER + Vector((xr, yr, sz * HALF))))
edges = []
for i, (key_a, point_a) in enumerate(grid):
    for key_b, point_b in grid[i + 1:]:
        if sum(1 for k in range(3) if key_a[k] == key_b[k]) == 2:
            edges.append((point_a, point_b))
for a, b in edges:
    add_rod(a, b, 0.018, WHITE)

# ---------------------------------------------------------------------------
# Camera and lights
# ---------------------------------------------------------------------------
bpy.ops.object.camera_add(location=(7.0, -9.0, 7.2))
camera = bpy.context.active_object
camera.data.type = "ORTHO"
camera.data.ortho_scale = 9.2
scene.camera = camera

target = bpy.data.objects.new("CameraTarget", None)
bpy.context.collection.objects.link(target)
target.location = (0.0, 0.0, 1.15)
constraint = camera.constraints.new("TRACK_TO")
constraint.target = target
constraint.track_axis = "TRACK_NEGATIVE_Z"
constraint.up_axis = "UP_Y"


def area_light(name, location, energy, size, color=(1.0, 1.0, 1.0)):
    bpy.ops.object.light_add(type="AREA", location=location)
    light = bpy.context.active_object
    light.name = name
    light.data.energy = energy
    light.data.shape = "DISK"
    light.data.size = size
    light.data.color = color
    return light


area_light("Key", (4.5, -5.5, 8.0), 1300, 5.0, (1.0, 0.97, 0.9))
area_light("Fill", (-5.0, -2.0, 4.5), 550, 4.0, (0.55, 0.72, 1.0))
area_light("Rim", (1.0, 5.0, 5.0), 900, 4.0, (0.7, 0.85, 1.0))

world = bpy.data.worlds.new("IconWorld")
scene.world = world
world.use_nodes = True
bg = world.node_tree.nodes["Background"]
bg.inputs["Color"].default_value = (0.012, 0.02, 0.04, 1.0)
bg.inputs["Strength"].default_value = 0.25

scene.render.filepath = RAW
bpy.ops.render.render(write_still=True)
print("ICON_RAW_SAVED", RAW)
