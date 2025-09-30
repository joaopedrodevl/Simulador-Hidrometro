package br.com.hidrometro.core.ui;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Objects;

import javax.imageio.ImageIO;
import javax.swing.JPanel;

public class Display extends JPanel {
    private static BufferedImage imagemHidrometro;
    private String digitos = "000000";
    private String nomeArquivoAnterior = "";
    private final int id;

    private int digitoMilharM3;
    private int digitoCentenaM3;
    private int digitoDezenaM3;
    private int digitoUnidadeM3;
    private int digitoCentenaLitros; // 0,1 m³
    private int digitoDezenaLitros; // 0,01 m³

    private int ponteiroLitros; // 0,001 m³
    private int ponteiroDecimosLitro; // 0,0001 m³

    public void atualizarValores(double volumeTotalM3) {
        long volumeEmDecimosLitro = (long) Math.floor(volumeTotalM3 * 10);

        ponteiroDecimosLitro = (int) (volumeEmDecimosLitro % 10);
        volumeEmDecimosLitro /= 10;

        ponteiroLitros = (int) (volumeEmDecimosLitro % 10);
        volumeEmDecimosLitro /= 10;

        digitoDezenaLitros = (int) (volumeEmDecimosLitro % 10);
        volumeEmDecimosLitro /= 10;

        digitoCentenaLitros = (int) (volumeEmDecimosLitro % 10);
        volumeEmDecimosLitro /= 10;

        digitoUnidadeM3 = (int) (volumeEmDecimosLitro % 10);
        volumeEmDecimosLitro /= 10;

        digitoDezenaM3 = (int) (volumeEmDecimosLitro % 10);
        volumeEmDecimosLitro /= 10;

        digitoCentenaM3 = (int) (volumeEmDecimosLitro % 10);
        volumeEmDecimosLitro /= 10;

        digitoMilharM3 = (int) (volumeEmDecimosLitro % 10);

        this.digitos = String.format("%d%d%d%d%d%d",
                digitoMilharM3, digitoCentenaM3, digitoDezenaM3,
                digitoUnidadeM3, digitoCentenaLitros, digitoDezenaLitros);

        repaint();
    }

    public String getDisplayFormatado() {
        return String.format(
                "%d%d%d%d,%d%d %d.%d",
                digitoMilharM3,
                digitoCentenaM3,
                digitoDezenaM3,
                digitoUnidadeM3,
                digitoCentenaLitros,
                digitoDezenaLitros,
                ponteiroLitros,
                ponteiroDecimosLitro);
    }

    public Display(int id) {
        this.id = id;
        try {
            String IMAGEM_HIDROMETRO = "/images/hidrometro.png";
            imagemHidrometro = ImageIO.read(Objects.requireNonNull(getClass().getResource(IMAGEM_HIDROMETRO)));
        } catch (IOException e) {
            e.printStackTrace();
            imagemHidrometro = null;
        }
        setPreferredSize(new Dimension(862, 660));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (imagemHidrometro != null) {
            g.drawImage(imagemHidrometro, 0, 0, this);
        }

        // Desenha dígitos
        g.setFont(new Font("Arial", Font.BOLD, 36));
        g.setColor(Color.BLACK);

        int xBase = 346;
        int yDigitos = 285;
        int espaco = 34;

        for (int i = 0; i < digitos.length(); i++) {
            g.drawString(String.valueOf(digitos.charAt(i)), xBase + i * espaco, yDigitos);
        }

        Graphics2D g2d = (Graphics2D) g.create();

        // Ponteiro água Decimos de Litro (do Meio)
        posicaoPonteiros(g2d, 434, 475, ponteiroDecimosLitro);

        // Ponteiro água Litro (da Direita)
        posicaoPonteiros(g2d, 555, 415, ponteiroLitros);
    }

    public void posicaoPonteiros(Graphics2D g2d, int centerX, int centerY, int digito) {
        double angulo = Math.toRadians(digito * 36 - 90);
        int TAMANHO_PONTEIRO = 30;
        int pontX = centerX + (int)(TAMANHO_PONTEIRO * Math.cos(angulo));
        int pontY = centerY + (int)(TAMANHO_PONTEIRO * Math.sin(angulo));

        g2d.setColor(new Color(140, 43, 45));
        g2d.setStroke(new BasicStroke(5));
        g2d.drawLine(centerX, centerY, pontX, pontY);
    }

    public void salvarImagemDoDisplay(String diretorio) {
        if (getWidth() <= 0 || getHeight() <= 0) return;
        if (this.digitos.equals("000000")) return;

        BufferedImage imagemHidrometro = new BufferedImage(getWidth(), getHeight(), BufferedImage.TYPE_INT_RGB);

        Graphics2D g2d = imagemHidrometro.createGraphics();

        this.paint(g2d);

        g2d.dispose();

        try {
            File diretorioDestino = new File(diretorio);
            if (!diretorioDestino.exists()) {
                diretorioDestino.mkdirs();
            }

            String nomeArquivo = String.format("%d_%d%d.jpeg", id, digitoCentenaLitros, digitoDezenaLitros);

            if (!nomeArquivo.equals(nomeArquivoAnterior)) {
                File arquivoDeSaida = new File(diretorio, nomeArquivo);

                ImageIO.write(imagemHidrometro, "jpeg", arquivoDeSaida);
                System.out.println("Imagem do display salva em: " + arquivoDeSaida.getAbsolutePath());
                nomeArquivoAnterior = nomeArquivo;
            }
        } catch (IOException e) {
            System.err.println("Erro ao salvar a imagem do display: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
