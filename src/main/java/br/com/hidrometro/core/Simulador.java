package br.com.hidrometro.core;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

import br.com.hidrometro.config.Configuracao;
import br.com.hidrometro.core.components.Hidrometro;
import br.com.hidrometro.core.events.FaltaAgua;
import br.com.hidrometro.core.ui.Display;
import br.com.hidrometro.core.ui.PainelControle;
import br.com.hidrometro.core.ui.PainelControleObserver;

public class Simulador implements PainelControleObserver, Runnable {
    private final Configuracao configuracao;
    private final Hidrometro hidrometro;
    private final FaltaAgua eventoFaltaAgua;
    private final PainelControle painelControle;

    private final JFrame frame;
    private final int id;
    private final AtomicBoolean running;
    private ScheduledExecutorService scheduler;

    public Simulador(Configuracao configuracao, Display display, PainelControle painelControle, int id) {
        this.configuracao = configuracao;
        this.id = id;
    try {
        var cfg = configuracao.getConfiguracaoDTO();
        br.com.hidrometro.core.components.CanoEntrada canoEntrada = new br.com.hidrometro.core.components.CanoEntrada(
            br.com.hidrometro.utils.TipoFluido.AGUA,
            cfg.diametroCanoEntradaEmMilimetros(),
            cfg.vazaoEmLitrosPorSegundoEntrada(),
            cfg.pressaoMinima()
        );

        br.com.hidrometro.core.components.CanoSaida canoSaida = new br.com.hidrometro.core.components.CanoSaida(
            br.com.hidrometro.utils.TipoFluido.AGUA,
            cfg.diametroCanoSaidaEmMilimetros(),
            cfg.vazaoEmLitrosPorSegundoSaida(),
            cfg.pressaoMaxima()
        );

        br.com.hidrometro.core.components.Medidor medidor = new br.com.hidrometro.core.components.Medidor(
            cfg.fatorPorcentagemArAConsiderar()
        );

        this.hidrometro = new br.com.hidrometro.core.components.Hidrometro(canoEntrada, canoSaida, medidor, display);
    } catch (Exception e) {
        throw new RuntimeException("Erro ao criar componentes do hidrômetro", e);
    }
        this.painelControle = painelControle;
        this.eventoFaltaAgua = new FaltaAgua(
            this.configuracao.getConfiguracaoDTO().duracaoMinimaEmSegundosDaFaltaDeAgua(),
            this.configuracao.getConfiguracaoDTO().duracaoMaximaEmSegundosDaFaltaDeAgua()
        );
        this.running = new AtomicBoolean(false);

        frame = new JFrame("Simulador de Hidrômetro " + id + " - " + 
            LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")));
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.add(this.hidrometro.getDisplay());
        frame.pack();
        frame.setLocation(id * 50, id * 50); // Posiciona as janelas em cascata
        frame.setVisible(true);

        this.painelControle.setVisible(true);
        this.painelControle.addObserver(this);
    }

    @Override
    public void run() {
        if (!running.compareAndSet(false, true)) {
            return;
        }

        try {
            scheduler = Executors.newScheduledThreadPool(3);
            int tempoDisplay = this.configuracao.getConfiguracaoDTO().atualizarDisplayHidrometroEmSegundos();
            int tempoSimulacao = this.configuracao.getConfiguracaoDTO().tempoSimulacaoEmSegundos();

            this.eventoFaltaAgua.gerarFaltaDeAgua(this.configuracao.getConfiguracaoDTO().quantasVezesDeveFaltarAguaPorDia(), this.configuracao.getConfiguracaoDTO().duracaoMinimaEmSegundosDaFaltaDeAgua(), this.configuracao.getConfiguracaoDTO().duracaoMaximaEmSegundosDaFaltaDeAgua());

            scheduler.scheduleAtFixedRate(() -> {
                if (running.get()) {
                    try {
                        this.hidrometro.medir(this.eventoFaltaAgua.getFaltasDeAgua());
                        this.hidrometro.getDisplay().salvarImagemDoDisplay(
                            this.configuracao.getConfiguracaoDTO().diretorioSalvarImagens() + "/hidrometro" + id
                        );
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }, 0, 10, TimeUnit.MILLISECONDS);

            scheduler.scheduleAtFixedRate(() -> {
                if (running.get()) {
                    this.painelControle.atualizarStatusSimulacao(
                        this.hidrometro.emFaltaDeAgua(),
                        this.hidrometro.getCanoEntrada().getPressao()
                    );
                }
            }, 0, 1, TimeUnit.SECONDS);

            scheduler.scheduleAtFixedRate(() -> {
                if (running.get()) {
                    SwingUtilities.invokeLater(() -> {
                        this.hidrometro.getDisplay().atualizarValores(
                            this.hidrometro.getValorPassagemAguaTotalAtual()
                        );
                        frame.setTitle("Simulador de Hidrômetro " + id + " - " +
                            LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"))
                        );
                    });
                }
            }, 0, tempoDisplay, TimeUnit.SECONDS);

            scheduler.schedule(this::stop, tempoSimulacao, TimeUnit.SECONDS);
        } catch (IllegalArgumentException ignored) {}

    }

    public void stop() {
        if (running.compareAndSet(true, false)) {
            if (scheduler != null) {
                scheduler.shutdown();
                try {
                    if (!scheduler.awaitTermination(5, TimeUnit.SECONDS)) {
                        scheduler.shutdownNow();
                    }
                } catch (InterruptedException e) {
                    scheduler.shutdownNow();
                    Thread.currentThread().interrupt();
                }
            }
            SwingUtilities.invokeLater(() -> {
                frame.setTitle("Simulador de Hidrômetro " + id + " - " +
                    LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")) +
                    " - Simulação Encerrada"
                );
            });
        }
    }

    @Override
    public synchronized void onVazaoEntradaAlterada(double novaVazao) throws Exception {
        System.out.println("HIDRÔMETRO " + id + " - PARÂMETRO ALTERADO: nova vazão de entrada: " + novaVazao);
        this.hidrometro.getCanoEntrada().setVazao(novaVazao);
        painelControle.atualizarInfo("Vazão alterada/limitada em " + this.hidrometro.getCanoEntrada().getVazao() + " l/s");
    }
}
