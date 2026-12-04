"""Gera DevilModels.java e as texturas (PNG) a partir da mesma descrição, para ficarem sempre consistentes.
Coordenadas "naturais": x = esquerda/direita, y = altura (pixels, 16 px = 1 bloco), z = frente (+).
"""
import random, sys
from PIL import Image

OUT_JAVA = sys.argv[1]
OUT_TEX = sys.argv[2]
SIZE = 128

def hx(h):
    h = h.lstrip('#'); return tuple(int(h[i:i+2], 16) for i in (0, 2, 4))

def B(cx, cy, cz, w, h, d, color, front=None, stripes=None):
    return dict(c=(cx, cy, cz), s=(w, h, d), color=color, front=front or [], stripes=stripes or [])

def P(name, px, py, pz, boxes):
    return dict(name=name, p=(px, py, pz), boxes=boxes)

O, O2, G, DK = '#e4772c', '#f2a05a', '#9aa0a6', '#1a1a1a'
pochita = [
    P('body', 0, 0, 0, [B(0, 6.5, 0, 6, 5, 8, O, stripes=[(3, 2, O2)])]),
    P('head', 0, 9.5, 4.5, [
        B(0, 0, 0, 6, 6, 5, O, front=[(1, 2, 1, 2, DK), (4, 2, 1, 2, DK), (2, 4, 2, 1, '#6b2d0f')]),
        B(0, 4, 2, 2, 2, 9, G, front=[(0, 0, 2, 2, DK)]),            # lâmina da motosserra
        B(1.5, 4, -1, 1, 1, 1, DK), B(-1.5, 4, -1, 1, 1, 1, DK),     # dentes da corrente
        B(1.5, 4, 2, 1, 1, 1, DK), B(-1.5, 4, 2, 1, 1, 1, DK),
        B(1.5, 4, 5, 1, 1, 1, DK), B(-1.5, 4, 5, 1, 1, 1, DK),
        B(-2, 3.5, -1.5, 2, 2, 1, O), B(2, 3.5, -1.5, 2, 2, 1, O),   # orelhas
    ]),
    P('leg_fl', 2, 4, 2.5, [B(0, -2, 0, 2, 4, 2, O)]),
    P('leg_fr', -2, 4, 2.5, [B(0, -2, 0, 2, 4, 2, O)]),
    P('leg_bl', 2, 4, -2.5, [B(0, -2, 0, 2, 4, 2, O)]),
    P('leg_br', -2, 4, -2.5, [B(0, -2, 0, 2, 4, 2, O)]),
    P('tail', 0, 8, -4, [B(0, 0.5, -2, 1, 1, 4, O)]),
]

ROBE, GOLD, PALE, EYE = '#241a36', '#b8963e', '#d9d6e8', '#7a1fff'
future = [
    P('skirt', 0, 0, 0, [B(0, 6, 0, 10, 12, 7, ROBE, stripes=[(10, 2, GOLD)])]),
    P('body', 0, 0, 0, [B(0, 17, 0, 8, 10, 4, ROBE, front=[(3, 0, 2, 10, GOLD)])]),
    P('head', 0, 26, 0, [
        B(0, 0, 0, 8, 8, 8, PALE, front=[(1, 3, 2, 1, EYE), (5, 3, 2, 1, EYE), (3, 5, 2, 1, EYE), (3, 1, 2, 1, EYE)]),
        B(0, 1, -4.5, 9, 10, 3, ROBE), B(0, 4.5, 0, 9, 1, 9, ROBE),   # capuz
    ]),
    P('arm_l', 5.5, 22, 0, [B(0, -5.5, 0, 3, 11, 3, ROBE, stripes=[(9, 2, GOLD)])]),
    P('arm_r', -5.5, 22, 0, [B(0, -5.5, 0, 3, 11, 3, ROBE, stripes=[(9, 2, GOLD)])]),
]

BK, BK2, FIRE = '#1b1b22', '#2b2b2b', '#ff5a1f'
bomb = [
    P('leg_l', 1.5, 8, 0, [B(0, -4, 0, 3, 8, 3, BK)]),
    P('leg_r', -1.5, 8, 0, [B(0, -4, 0, 3, 8, 3, BK)]),
    P('body', 0, 0, 0, [B(0, 12.5, 0, 6, 9, 3, BK, stripes=[(3, 2, FIRE)])]),
    P('arm_l', 4, 17, 0, [B(0, -4.5, 0, 2, 9, 2, BK)]),
    P('arm_r', -4, 17, 0, [B(0, -4.5, 0, 2, 9, 2, BK)]),
    P('head', 0, 21, 0, [
        B(0, 0, 0, 8, 8, 8, BK2, front=[(1, 3, 2, 2, FIRE), (5, 3, 2, 2, FIRE), (2, 6, 4, 1, FIRE)]),
        B(0, 5, 0, 1, 3, 1, '#6b4a2b'), B(0, 7, 0, 1, 1, 1, '#ffcc33'),   # pavio + faísca
    ]),
]

W, R = '#f3f1ea', '#c0392b'
fox = [
    P('body', 0, 0, 0, [B(0, 9, 0, 6, 6, 10, W, stripes=[(2, 1, R)])]),
    P('leg_fl', 2.5, 6, 3.5, [B(0, -3, 0, 2, 6, 2, W, stripes=[(4, 2, R)])]),
    P('leg_fr', -2.5, 6, 3.5, [B(0, -3, 0, 2, 6, 2, W, stripes=[(4, 2, R)])]),
    P('leg_bl', 2.5, 6, -3.5, [B(0, -3, 0, 2, 6, 2, W, stripes=[(4, 2, R)])]),
    P('leg_br', -2.5, 6, -3.5, [B(0, -3, 0, 2, 6, 2, W, stripes=[(4, 2, R)])]),
    P('head', 0, 12.5, 6, [
        B(0, 0, 0, 6, 5, 6, W, front=[(1, 1, 1, 1, '#d4a017'), (4, 1, 1, 1, '#d4a017')]),
        B(-2, 3.5, -1, 2, 3, 1, R), B(2, 3.5, -1, 2, 3, 1, R),
        B(0, -1, 5, 3, 3, 4, W, front=[(1, 0, 1, 1, DK)]),
        B(0, -3.5, 3.5, 5, 2, 7, R),                                    # mandíbula aberta
        B(1.5, -2.2, 6.5, 1, 1, 1, '#ffffff'), B(-1.5, -2.2, 6.5, 1, 1, 1, '#ffffff'),
    ]),
    P('tail', 0, 10, -5, [B(0, 0, -4, 3, 3, 8, W), B(0, 0, -8.5, 3, 3, 1, R)]),
    P('tail2', 2.5, 10, -5, [B(0, 0, -4, 3, 3, 8, W), B(0, 0, -8.5, 3, 3, 1, R)]),
    P('tail3', -2.5, 10, -5, [B(0, 0, -4, 3, 3, 8, W), B(0, 0, -8.5, 3, 3, 1, R)]),
]

GH, GH2 = '#cfe8ff', '#8fb8e0'
ghost = [
    P('forearm', 0, 0, 0, [B(0, 8, 0, 4, 16, 4, GH, stripes=[(0, 2, GH2), (14, 2, GH2)])]),
    P('head', 0, 16, 0, [      # a "mão" gigante
        B(0, 3.5, 0, 8, 7, 3, GH, front=[(2, 2, 4, 3, '#ffffff'), (3, 3, 2, 1, '#c0151b')]),
        B(-3, 10, 0, 2, 6, 2, GH), B(-1, 10.5, 0, 2, 7, 2, GH), B(1, 10.5, 0, 2, 7, 2, GH), B(3, 10, 0, 2, 6, 2, GH),
        B(5, 3, 0, 2, 4, 2, GH2),
    ]),
]

K, K2, WH, RED = '#0d0d12', '#3a1a4a', '#e8e8e8', '#ff1a1a'
darkness = [
    P('leg_l', 2.5, 12, 0, [B(0, -6, 0, 5, 12, 5, K)]),
    P('leg_r', -2.5, 12, 0, [B(0, -6, 0, 5, 12, 5, K)]),
    P('body', 0, 0, 0, [B(0, 19, 0, 10, 14, 6, K, stripes=[(5, 1, K2), (8, 1, K2)])]),
    P('arm_l', 7, 26, 0, [B(0, -7, 0, 4, 14, 4, K), B(0, -14.5, 0, 4, 1, 4, WH)]),
    P('arm_r', -7, 26, 0, [B(0, -7, 0, 4, 14, 4, K), B(0, -14.5, 0, 4, 1, 4, WH)]),
    P('head', 0, 30, 0, [
        B(0, 0, 0, 8, 8, 8, K, front=[(1, 3, 2, 2, RED), (5, 3, 2, 2, RED), (1, 6, 6, 1, WH)]),
        B(3, 6, 0, 2, 5, 2, WH), B(-3, 6, 0, 2, 5, 2, WH),
    ]),
]

DEVILS = [('POCHITA', 'pochita', pochita), ('FUTURE', 'future_devil', future), ('BOMB', 'bomb_devil', bomb),
          ('FOX', 'fox_devil', fox), ('GHOST', 'ghost_devil', ghost), ('DARKNESS', 'darkness_devil', darkness)]

def shade(c, f):
    return tuple(max(0, min(255, int(v * f))) for v in c)

def pack(parts):
    x = y = rowh = 0
    for part in parts:
        for b in part['boxes']:
            w, h, d = b['s']; fw, fh = 2 * d + 2 * w, d + h
            if x + fw > SIZE: x, y, rowh = 0, y + rowh, 0
            b['uv'] = (x, y); x += fw; rowh = max(rowh, fh)
    if y + rowh > SIZE: raise SystemExit('textura cheia')

def paint(img, b, rnd):
    u, v = b['uv']; w, h, d = b['s']; base = hx(b['color'])
    faces = {'top': (u + d, v, w, d, 1.15), 'bottom': (u + d + w, v, w, d, 0.7),
             'right': (u, v + d, d, h, 0.95), 'front': (u + d, v + d, w, h, 1.0),
             'left': (u + d + w, v + d, d, h, 0.95), 'back': (u + 2 * d + w, v + d, w, h, 0.85)}
    for name, (fx, fy, fw, fh, f) in faces.items():
        for i in range(fw):
            for j in range(fh):
                n = rnd.randint(-7, 7)
                img.putpixel((fx + i, fy + j), tuple(max(0, min(255, int(c * f) + n)) for c in base) + (255,))
        if name != 'top' and name != 'bottom':
            for (sy, sh, sc) in b['stripes']:
                for i in range(fw):
                    for j in range(sy, min(sy + sh, fh)):
                        img.putpixel((fx + i, fy + j), hx(sc) + (255,))
    fx, fy = u + d, v + d
    for (rx, ry, rw, rh, rc) in b['front']:
        for i in range(rw):
            for j in range(rh):
                if rx + i < w and ry + j < h:
                    img.putpixel((fx + rx + i, fy + ry + j), hx(rc) + (255,))

def f(x): return repr(float(x)) + 'f'

java = ['package com.chainsawdevils.client;', '',
        'import com.chainsawdevils.DevilKind;',
        'import net.minecraft.client.model.*;', '',
        '/** GERADO por tools_gen_models.py — edite o script e rode de novo, ou edite este arquivo à mão. */',
        'public class DevilModels {',
        '    public static TexturedModelData create(DevilKind kind) {',
        '        return switch (kind) {']
for const, _, _ in DEVILS:
    java.append(f'            case {const} -> {const.lower()}();')
java += ['        };', '    }', '']

for const, tex, parts in DEVILS:
    pack(parts)
    img = Image.new('RGBA', (SIZE, SIZE), (0, 0, 0, 0)); rnd = random.Random(tex)
    java += [f'    private static TexturedModelData {const.lower()}() {{',
             '        ModelData data = new ModelData();', '        ModelPartData root = data.getRoot();']
    for part in parts:
        px, py, pz = part['p']
        b_lines = ['ModelPartBuilder.create()']
        for b in part['boxes']:
            paint(img, b, rnd)
            (cx, cy, cz), (w, h, d) = b['c'], b['s']
            b_lines.append(f'.uv({b["uv"][0]}, {b["uv"][1]}).cuboid({f(cx - w / 2)}, {f(-(cy + h / 2))}, {f(-(cz + d / 2))}, {f(w)}, {f(h)}, {f(d)})')
        java.append(f'        root.addChild("{part["name"]}", {"".join(b_lines)}, ModelTransform.pivot({f(px)}, {f(24 - py)}, {f(-pz)}));')
    java += [f'        return TexturedModelData.of(data, {SIZE}, {SIZE});', '    }', '']
    img.save(f'{OUT_TEX}/{tex}.png')
java.append('}')
open(OUT_JAVA, 'w').write('\n'.join(java) + '\n')
print('ok')
