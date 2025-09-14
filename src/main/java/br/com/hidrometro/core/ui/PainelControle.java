package br.com.hidrometro.core.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class PainelControle extends JFrame {

    private final List<PainelControleObserver> observers = new ArrayList<>();

    private final JTextField inputVazao;
    private final JLabel labelInfo;
    private final JButton botaoAtualizar;

    private JLabel labelStatusAgua;
    private JLabel labelPressaoEntrada;

    public PainelControle(double vazaoEntrada) {
        setTitle("Painel de Controle");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocation(1710, 170);

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.2; // Rótulo ocupa menos espaço
        panel.add(new JLabel("Vazão Entrada (L/s):"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 0.8;
        inputVazao = new JTextField(Double.toString(vazaoEntrada), 10);
        panel.add(inputVazao, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        botaoAtualizar = new JButton("Atualizar Vazão");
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
        labelPressaoEntrada = new JLabel("Pressão Entrada: Calculando...");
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
            labelInfo.setText("Erro: Valor de vazão inválido.");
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