package br.com.hidrometro.core;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import com.fasterxml.jackson.databind.ObjectMapper;

import br.com.hidrometro.config.Configuracao;
import br.com.hidrometro.core.ui.Display;
import br.com.hidrometro.core.ui.PainelControle;
import br.com.hidrometro.dto.ConfiguracaoDTO;

public class GerenciadorHidrometros {
    private final List<Simulador> simuladores;
    private final List<Thread> threads;
    private final ExecutorService executorService;
    
    private final ObjectMapper mapper;

    public GerenciadorHidrometros() {
        this.mapper = new ObjectMapper();
        this.simuladores = new ArrayList<>();
        this.threads = new ArrayList<>();
        this.executorService = Executors.newFixedThreadPool(5);
    }

    public void inicializarHidrometros(List<ConfiguracaoDTO> configuracoes) {
        for (int i = 0; i < configuracoes.size(); i++) {
            ConfiguracaoDTO config = configuracoes.get(i);

            Display display = new Display(i + 1);
            PainelControle painelControle = new PainelControle(i + 1);
            
            Configuracao novaConfig = new Configuracao(mapper, config);
            Simulador simulador = new Simulador(novaConfig, display, painelControle, i + 1);
            simuladores.add(simulador);
            
            Thread thread = new Thread(simulador);
            threads.add(thread);
        }
    }

    public void iniciarSimulacao() {
        for (Thread thread : threads) {
            executorService.submit(thread);
        }
    }

    public void pararSimulacao() {
        executorService.shutdown();
        try {
            if (!executorService.awaitTermination(60, TimeUnit.SECONDS)) {
                executorService.shutdownNow();
            }
        } catch (InterruptedException e) {
            executorService.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }

    public List<Simulador> getSimuladores() {
        return simuladores;
    }
}