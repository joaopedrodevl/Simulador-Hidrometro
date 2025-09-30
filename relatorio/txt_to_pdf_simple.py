#!/usr/bin/env python3
# Gera um PDF simples, multi-página, sem dependências externas.
# Usa a fonte Type1 Helvetica (não embutida) e escreve texto linha a linha.

import os
import math

INPUT = 'relatorio/relatorio_diff.txt'
OUTPUT = 'relatorio/relatorio_diff.pdf'

PAGE_WIDTH = 595  # A4 72dpi width ~595
PAGE_HEIGHT = 842
MARGIN = 40
LINE_HEIGHT = 12
FONT_SIZE = 10
MAX_CHARS_PER_LINE = 95

def escape_pdf_text(s):
    return s.replace('\\', '\\\\').replace('(', '\\(').replace(')', '\\)')

def wrap_text(text, max_chars):
    words = text.split(' ')
    lines = []
    cur = ''
    for w in words:
        if cur == '':
            cur = w
        elif len(cur) + 1 + len(w) <= max_chars:
            cur += ' ' + w
        else:
            lines.append(cur)
            cur = w
    if cur != '':
        lines.append(cur)
    return lines

with open(INPUT, 'r', encoding='utf-8') as f:
    paragraphs = f.read().split('\n')

lines = []
for p in paragraphs:
    if p.strip() == '':
        lines.append('')
    else:
        wrapped = wrap_text(p, MAX_CHARS_PER_LINE)
        lines.extend(wrapped)

lines_per_page = int((PAGE_HEIGHT - 2 * MARGIN) // LINE_HEIGHT)
num_pages = max(1, math.ceil(len(lines) / lines_per_page))

objs = []
content_objs = []
page_objs = []

# Build content streams
for pi in range(num_pages):
    start = pi * lines_per_page
    end = start + lines_per_page
    page_lines = lines[start:end]
    y_start = PAGE_HEIGHT - MARGIN
    # Build text stream
    stream_lines = []
    stream_lines.append('BT')
    stream_lines.append(f'/F1 {FONT_SIZE} Tf')
    # move to start position
    # using text matrix positioning
    stream_lines.append(f'{MARGIN} {y_start} Td')
    for i, l in enumerate(page_lines):
        esc = escape_pdf_text(l)
        stream_lines.append(f'({esc}) Tj')
        # move down
        if i != len(page_lines) - 1:
            stream_lines.append(f'0 {-LINE_HEIGHT} Td')
    stream_lines.append('ET')
    content = '\n'.join(stream_lines).encode('utf-8')
    content_objs.append(content)

# Now write PDF objects
with open(OUTPUT, 'wb') as out:
    xref = []
    def write_obj(num, data_bytes):
        xref.append(out.tell())
        out.write(f"{num} 0 obj\n".encode('utf-8'))
        out.write(data_bytes)
        out.write(b"\nendobj\n")

    # Header
    out.write(b"%PDF-1.4\n%\xe2\xe3\xcf\xd3\n")

    # Font object (4)
    font_obj_num = 4
    font_obj = b"<< /Type /Font /Subtype /Type1 /BaseFont /Helvetica >>"
    write_obj(font_obj_num, font_obj)

    # Content objects start at 5
    content_obj_nums = []
    for i, c in enumerate(content_objs):
        num = 5 + i
        content_obj_nums.append(num)
        content_stream = b"<< /Length %d >>\nstream\n" % len(c) + c + b"\nendstream"
        write_obj(num, content_stream)

    # Page objects
    page_obj_nums = []
    for i, content_num in enumerate(content_obj_nums):
        pnum = 100 + i
        page_obj_nums.append(pnum)
        page_dict = (
            b"<< /Type /Page /Parent 2 0 R /Resources << /Font << /F1 4 0 R >> >> "
            b"/MediaBox [0 0 %d %d] /Contents %d 0 R >>" % (PAGE_WIDTH, PAGE_HEIGHT, content_num)
        )
        write_obj(pnum, page_dict)

    # Pages object (2)
    kids = b'[' + b' '.join([f"{p} 0 R".encode('utf-8') for p in page_obj_nums]) + b']'
    pages_obj = b"<< /Type /Pages /Kids " + kids + b" /Count %d >>" % (len(page_obj_nums))
    write_obj(2, pages_obj)

    # Catalog object (1)
    catalog_obj = b"<< /Type /Catalog /Pages 2 0 R >>"
    write_obj(1, catalog_obj)

    # xref
    xref_start = out.tell()
    out.write(b"xref\n")
    out.write(f"0 {len(xref)+1}\n".encode('utf-8'))
    out.write(b"0000000000 65535 f \n")
    for off in xref:
        out.write(f"{off:010d} 00000 n \n".encode('utf-8'))

    # trailer
    out.write(b"trailer\n")
    out.write(b"<<\n")
    out.write(f"/Size {len(xref)+1}\n".encode('utf-8'))
    out.write(b"/Root 1 0 R\n")
    out.write(b">>\nstartxref\n")
    out.write(f"{xref_start}\n".encode('utf-8'))
    out.write(b"%%EOF\n")

print('PDF gerado em:', os.path.abspath(OUTPUT))
