from reportlab.lib.pagesizes import A4
from reportlab.pdfgen import canvas
import textwrap

input_path = 'relatorio/relatorio_diff.txt'
output_path = 'relatorio/relatorio_diff.pdf'

with open(input_path, 'r', encoding='utf-8') as f:
    text = f.read()

lines = []
for paragraph in text.split('\n'):
    wrapped = textwrap.wrap(paragraph, width=100)
    if not wrapped:
        lines.append('')
    else:
        lines.extend(wrapped)

c = canvas.Canvas(output_path, pagesize=A4)
width, height = A4
margin = 40
y = height - margin
line_height = 12

c.setFont('Helvetica', 10)
for line in lines:
    if y < margin:
        c.showPage()
        c.setFont('Helvetica', 10)
        y = height - margin
    c.drawString(margin, y, line)
    y -= line_height

c.save()
print('PDF generated at', output_path)
