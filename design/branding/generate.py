"""Convert approved Figma SVG artwork to Android vectors and legacy launcher PNGs.

Run with Python 3, cairosvg and Pillow. Geometry comes directly from the SVGs;
only the native launcher/splash padding, colors for monochrome, and masks differ.
"""
from pathlib import Path
import io
import xml.etree.ElementTree as ET
import cairosvg
from PIL import Image

HERE = Path(__file__).resolve().parent
RES = HERE.parents[1] / 'app/src/main/res'
SVG = '{http://www.w3.org/2000/svg}'
ANDROID = 'http://schemas.android.com/apk/res/android'
ET.register_namespace('android', ANDROID)


def vector(source, target, size, mark_size, monochrome=False):
    root = ET.parse(HERE / source).getroot()
    width = float(root.attrib['width'])
    scale = mark_size / width
    offset = (size - mark_size) / 2
    out = ET.Element('vector', {
        f'{{{ANDROID}}}width': f'{size}dp', f'{{{ANDROID}}}height': f'{size}dp',
        f'{{{ANDROID}}}viewportWidth': str(size), f'{{{ANDROID}}}viewportHeight': str(size),
    })
    group = ET.SubElement(out, 'group', {
        f'{{{ANDROID}}}translateX': str(offset), f'{{{ANDROID}}}translateY': str(offset),
        f'{{{ANDROID}}}scaleX': str(scale), f'{{{ANDROID}}}scaleY': str(scale),
    })
    # Retain the SVG's viewport clip, including its round stroke endpoints.
    ET.SubElement(group, 'clip-path', {f'{{{ANDROID}}}pathData': f'M0,0H{width}V{width}H0Z'})

    def visit(node, opacity=1):
        opacity *= float(node.get('opacity', 1))
        if node.tag == SVG + 'path':
            attrs = {'pathData': node.attrib['d']}
            for svg_key, android_key in [('fill', 'fillColor'), ('stroke', 'strokeColor'),
                ('stroke-width', 'strokeWidth'), ('stroke-linecap', 'strokeLineCap'),
                ('stroke-linejoin', 'strokeLineJoin')]:
                value = node.get(svg_key)
                if value and value != 'none':
                    attrs[android_key] = '#FFFFFF' if monochrome and android_key.endswith('Color') else {'white': '#FFFFFF'}.get(value, value)
            if 'fillColor' in attrs:
                attrs['fillAlpha'] = str(1 if monochrome else opacity)
            if 'strokeColor' in attrs:
                attrs['strokeAlpha'] = str(1 if monochrome else opacity)
            ET.SubElement(group, 'path', {f'{{{ANDROID}}}{k}': v for k, v in attrs.items()})
        elif node.tag != SVG + 'defs':
            for child in node:
                visit(child, opacity)
    visit(root)
    dest = RES / target
    dest.parent.mkdir(parents=True, exist_ok=True)
    ET.indent(out)
    dest.write_text('<?xml version="1.0" encoding="utf-8"?>\n<!-- Generated from the approved Figma Nine Keys SVG; see design/branding/generate.py. -->\n' + ET.tostring(out, encoding='unicode') + '\n')


vector('nine-keys-on-purple.svg', 'drawable/ic_launcher_foreground.xml', 108, 50.4)
vector('nine-keys-on-purple.svg', 'drawable/ic_launcher_monochrome.xml', 108, 50.4, True)
vector('nine-keys-on-light.svg', 'drawable/ic_splash_logo.xml', 288, 144)
vector('nine-keys-on-dark.svg', 'drawable-night/ic_splash_logo.xml', 288, 144)

art = (HERE / 'nine-keys-on-purple.svg').read_text()
for density, pixels in [('mdpi', 48), ('hdpi', 72), ('xhdpi', 96), ('xxhdpi', 144), ('xxxhdpi', 192)]:
    folder = RES / f'mipmap-{density}'
    for round_icon in [False, True]:
        mask = '<circle cx="36" cy="36" r="36"' if round_icon else '<rect width="72" height="72" rx="18"'
        svg = f'<svg xmlns="http://www.w3.org/2000/svg" width="72" height="72" viewBox="0 0 72 72">{mask} fill="#6750A4"/><g transform="translate(10.8 10.8)">{art}</g></svg>'
        name = 'ic_launcher_round' if round_icon else 'ic_launcher'
        folder.mkdir(parents=True, exist_ok=True)
        (folder / f'{name}.webp').unlink(missing_ok=True)
        png = cairosvg.svg2png(bytestring=svg.encode(), output_width=pixels * 4, output_height=pixels * 4)
        Image.open(io.BytesIO(png)).resize((pixels, pixels), Image.Resampling.LANCZOS).save(folder / f'{name}.png')

# Shareable preview: the app tile and both splash treatments.
from PIL import ImageDraw
preview = Image.new('RGB', (900, 420), '#FEF7FF')
draw = ImageDraw.Draw(preview)
draw.rectangle((600, 0, 900, 420), fill='#141218')
for i, (source, background) in enumerate([('nine-keys-on-purple.svg', '#6750A4'), ('nine-keys-on-light.svg', None), ('nine-keys-on-dark.svg', None)]):
    if background:
        draw.rounded_rectangle((78, 138, 222, 282), radius=36, fill=background)
        mark_size = 101
    else:
        mark_size = 144
    icon = Image.open(io.BytesIO(cairosvg.svg2png(url=str(HERE / source), output_width=mark_size * 4, output_height=mark_size * 4))).resize((mark_size, mark_size), Image.Resampling.LANCZOS)
    preview.paste(icon, (i * 300 + (300 - mark_size) // 2, (420 - mark_size) // 2), icon)
preview.save(HERE / 'preview.png')
