from reportlab.lib.pagesizes import A4
from reportlab.pdfbase import pdfmetrics
from reportlab.pdfbase.ttfonts import TTFont
from reportlab.pdfgen import canvas
import os
import textwrap

INPUT = 'relatorio/relatorio_diff.txt'
OUTPUT = 'relatorio/relatorio_diff_utf8.pdf'

# Try common TTF fonts on Windows/Linux
COMMON_FONTS = [
    r'C:\Windows\Fonts\arial.ttf',
    r'C:\Windows\Fonts\ARIAL.TTF',
    '/usr/share/fonts/truetype/dejavu/DejaVuSans.ttf',
    '/usr/share/fonts/truetype/liberation/LiberationSans-Regular.ttf'
]

font_path = None
for p in COMMON_FONTS:
    if os.path.exists(p):
        font_path = p
        break

if font_path is None:
    print('No TTF font found in common locations. Please install DejaVuSans or provide a TTF. Aborting.')
    raise SystemExit(1)

pdfmetrics.registerFont(TTFont('CustomFont', font_path))

c = canvas.Canvas(OUTPUT, pagesize=A4)
width, height = A4
margin = 40
y = height - margin
line_height = 14
c.setFont('CustomFont', 12)

with open(INPUT, 'r', encoding='utf-8') as f:
    for paragraph in f:
        paragraph = paragraph.rstrip('\n')
        if paragraph == '':
            y -= line_height
            if y < margin:
                c.showPage()
                c.setFont('CustomFont', 12)
                y = height - margin
            continue
        wrapped = textwrap.wrap(paragraph, width=95)
        for line in wrapped:
            if y < margin:
                c.showPage()
                c.setFont('CustomFont', 12)
                y = height - margin
            c.drawString(margin, y, line)
            y -= line_height

c.save()
print('PDF created at', os.path.abspath(OUTPUT))
