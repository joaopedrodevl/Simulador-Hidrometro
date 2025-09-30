package br.com.hidrometro;

import com.fasterxml.jackson.databind.ObjectMapper;

import br.com.hidrometro.config.Configuracao;
import br.com.hidrometro.core.GerenciadorHidrometros;
import br.com.hidrometro.dto.ConfiguracaoDTO;
import br.com.hidrometro.dto.ConfiguracoesMultiplasDTO;

public class Main {
    public static void main(String[] args) throws Exception {
        ConfiguracoesMultiplasDTO configuracoes = new ConfiguracoesMultiplasDTO();
        configuracoes.setNumeroHidrometros(5);
        ObjectMapper mapper = new ObjectMapper();
        ConfiguracaoDTO configBase = mapper.readValue(mapper.writeValueAsString(new Configuracao(mapper).getConfiguracaoDTO()), ConfiguracaoDTO.class);
        
        for (int i = 0; i < configuracoes.getNumeroHidrometros(); i++) {
            ConfiguracaoDTO config = mapper.readValue(mapper.writeValueAsString(configBase), ConfiguracaoDTO.class);
            ConfiguracaoDTO novoConfig = new ConfiguracaoDTO(
                config.diametroCanoEntradaEmMilimetros(),
                config.diametroCanoSaidaEmMilimetros(),
                config.fatorPorcentagemArAConsiderar(),
                config.vazaoEmLitrosPorSegundoEntrada(),
                config.vazaoEmLitrosPorSegundoSaida(),
                config.pressaoMinima(),
                config.pressaoMaxima(),
                config.quantasVezesDeveFaltarAguaPorDia(),
                config.duracaoMinimaEmSegundosDaFaltaDeAgua(),
                config.duracaoMaximaEmSegundosDaFaltaDeAgua(),
                config.tempoSimulacaoEmSegundos(),
                config.atualizarDisplayHidrometroEmSegundos(),
                config.diretorioSalvarImagens() + "/hidrometro" + (i + 1)
            );
            configuracoes.addConfiguracao(novoConfig);
        }

        GerenciadorHidrometros gerenciador = new GerenciadorHidrometros();
        gerenciador.inicializarHidrometros(configuracoes.getConfiguracoes());
        gerenciador.iniciarSimulacao();
    }

}