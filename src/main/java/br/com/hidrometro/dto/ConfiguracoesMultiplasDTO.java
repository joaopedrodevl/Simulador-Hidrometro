package br.com.hidrometro.dto;

import java.util.ArrayList;
import java.util.List;

public class ConfiguracoesMultiplasDTO {
    private int numeroHidrometros;
    private List<ConfiguracaoDTO> configuracoes;

    public ConfiguracoesMultiplasDTO() {
        this.numeroHidrometros = 1;
        this.configuracoes = new ArrayList<>();
    }

    public int getNumeroHidrometros() {
        return numeroHidrometros;
    }

    public void setNumeroHidrometros(int numeroHidrometros) {
        if (numeroHidrometros > 5) {
            throw new IllegalArgumentException("Número máximo de hidrômetros é 5");
        }
        this.numeroHidrometros = numeroHidrometros;
    }

    public List<ConfiguracaoDTO> getConfiguracoes() {
        return configuracoes;
    }

    public void setConfiguracoes(List<ConfiguracaoDTO> configuracoes) {
        this.configuracoes = configuracoes;
    }

    public void addConfiguracao(ConfiguracaoDTO configuracao) {
        if (this.configuracoes.size() >= 5) {
            throw new IllegalStateException("Número máximo de hidrômetros atingido");
        }
        this.configuracoes.add(configuracao);
    }
}