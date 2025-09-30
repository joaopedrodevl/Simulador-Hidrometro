from reportlab.lib.pagesizes import A4
from reportlab.lib.styles import ParagraphStyle, getSampleStyleSheet
from reportlab.platypus import SimpleDocTemplate, Paragraph, Spacer, Preformatted
from reportlab.lib.units import mm
import sys

# Paths
DIFF_PATH = r"c:\Users\pdnv2\OneDrive\Documentos\Hidrometrov2\Simulador-Hidrometro\relatorio\diff_origin_main_vs_dev_pablo.vieira.txt"
OUT_PDF = r"c:\Users\pdnv2\OneDrive\Documentos\Hidrometrov2\Simulador-Hidrometro\relatorio\relatorio_diff.pdf"

# Summary (pt-br)
SUMMARY = (
    "Resumo das alterações principais realizadas pelo colaborador:\n"
    "- Implementação de execução paralela (multithread) para até 5 hidrômetros ao mesmo tempo, via \"GerenciadorHidrometros\" e\n"
    "  adaptação da classe \"Simulador\" para rodar como tarefa (Runnable) com agendamento interno.\n"
    "- Cada hidrômetro agora possui instâncias independentes de \"Display\" e \"PainelControle\", com janelas separadas e diretórios de saída de imagens por hidrômetro.\n"
    "- Refatorações nas assinaturas dos componentes \"Cano\", \"CanoEntrada\", \"CanoSaida\" e \"Medidor\" para suportar pressão, vazão e cálculo entre componentes.\n"
    "- Adição de DTOs e suporte a múltiplas configurações (`ConfiguracoesMultiplasDTO`) para inicializar várias instâncias com parâmetros isolados.\n"
    "- Correções de compatibilidade de construtores e criação de objetos (ajustes no constructor e na inicialização em `Main` e `Simulador`).\n"
    "- Melhoria na gravação de imagens do display: implementação de `salvarImagemDoDisplay` em `Display` e organização de diretórios.\n"
    "- Correção de problemas de encoding (substituição de strings acentuadas que causavam falhas de compilação no Windows-1252) e ajustes menores de UI (titulos/labels sem acento quando necessário).\n"
    "- Build do projeto verificado com Gradle; os erros iniciais foram resolvidos e projeto compila com sucesso.\n\n"
)


def main():
    # Read diff
    try:
        with open(DIFF_PATH, 'r', encoding='utf-8', errors='replace') as f:
            diff_text = f.read()
    except Exception as e:
        print(f"Erro ao ler diff: {e}")
        sys.exit(1)

    doc = SimpleDocTemplate(OUT_PDF, pagesize=A4,
                            rightMargin=18*mm, leftMargin=18*mm,
                            topMargin=18*mm, bottomMargin=18*mm)

    styles = getSampleStyleSheet()
    normal = styles['Normal']
    normal.leading = 12
    normal.fontSize = 10

    title_style = ParagraphStyle(name='Title', parent=styles['Heading1'], fontSize=16, leading=18)
    subtitle_style = ParagraphStyle(name='Subtitle', parent=styles['Heading2'], fontSize=12, leading=14)
    code_style = ParagraphStyle('Code', fontName='Courier', fontSize=8, leading=10)

    story = []
    story.append(Paragraph('Relatório de diferenças: origin/main vs dev_pablo.vieira', title_style))
    story.append(Spacer(1, 6))
    story.append(Paragraph('Este relatório foi gerado automaticamente. Abaixo segue um resumo textual das alterações mais relevantes realizadas pelo colaborador seguido pelo diff completo extraído do repositório Git.', normal))
    story.append(Spacer(1, 12))

    # Summary paragraph(s)
    for line in SUMMARY.split('\n'):
        if line.strip() == '':
            story.append(Spacer(1, 6))
        else:
            story.append(Paragraph(line.replace('  ', '&nbsp;&nbsp;'), normal))
    story.append(Spacer(1, 12))

    story.append(Paragraph('Diff gerado pelo Git (origin/main..dev_pablo.vieira):', subtitle_style))
    story.append(Spacer(1, 6))

    # Add diff as preformatted monospaced block
    story.append(Preformatted(diff_text, code_style))

    try:
        doc.build(story)
        print(f"PDF gerado em: {OUT_PDF}")
    except Exception as e:
        print(f"Erro ao gerar PDF: {e}")
        sys.exit(2)


if __name__ == '__main__':
    main()
