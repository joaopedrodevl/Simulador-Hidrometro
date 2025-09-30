package br.com.hidrometro.core.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class PainelControle extends JFrame {
    private final int id;

    private final List<PainelControleObserver> observers = new ArrayList<>();

    private final JTextField inputVazao;
    private final JLabel labelInfo;
    private final JButton botaoAtualizar;

    private JLabel labelStatusAgua;
    private JLabel labelPressaoEntrada;

    public PainelControle(int id) {
        this.id = id;
    setTitle("Painel de Controle - Hidrometro " + id);
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocation(1710, 170 + (id * 250));

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
    gbc.weightx = 0.2; // Rotulo ocupa menos espaco
    panel.add(new JLabel("Vazao Entrada (L/s):"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 0.8;
        inputVazao = new JTextField("2.0", 10);
        panel.add(inputVazao, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
    botaoAtualizar = new JButton("Atualizar Vazao");
        panel.add(botaoAtualizar, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
    labelInfo = new JLabel("Clique em 'Atualizar' para aplicar.", SwingConstants.CENTER);
        panel.add(labelInfo, gbc);

        gbc.gridy = 4;
        gbc.anchor = GridBagConstraints.LINE_START;
        gbc.insets = new Insets(15, 5, 5, 5);
    labelStatusAgua = new JLabel("Status Água: Calculando...");
        panel.add(labelStatusAgua, gbc);

        gbc.gridy = 5;
        gbc.insets = new Insets(5, 5, 5, 5);
    labelPressaoEntrada = new JLabel("Pressao Entrada: Calculando...");
        panel.add(labelPressaoEntrada, gbc);

        add(panel);

        addListeners();
    }

    private void addListeners() {
        botaoAtualizar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                notificarVazao();
                labelInfo.setText("Valores atualizados com sucesso!");
            }
        });
    }

    public void addObserver(PainelControleObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(PainelControleObserver observer) {
        observers.remove(observer);
    }

    private void notificarVazao() {
        try {
            double novaVazao = Double.parseDouble(inputVazao.getText().replace(',', '.'));
            for (PainelControleObserver observer : observers) {
                observer.onVazaoEntradaAlterada(novaVazao);
            }
        } catch (NumberFormatException ex) {
            labelInfo.setText("Erro: Valor de vazao invalido.");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void atualizarInfo(String texto) {
        SwingUtilities.invokeLater(() -> labelInfo.setText(texto));
    }

    public void atualizarStatusSimulacao(boolean emFaltaAgua, double pressaoAtual) {
        SwingUtilities.invokeLater(() -> {
            labelStatusAgua.setText("Status Água: " + (emFaltaAgua ? "FALTA DE ÁGUA" : "Normal"));
            labelStatusAgua.setForeground(emFaltaAgua ? Color.RED : Color.BLACK);

            labelPressaoEntrada.setText(String.format("Pressão Atual: %.2f bar", pressaoAtual));
        });
    }
}