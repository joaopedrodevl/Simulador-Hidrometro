package br.com.hidrometro.dto;

public record ConfiguracaoDTO (
        double diametroCanoEntradaEmMilimetros,
        double diametroCanoSaidaEmMilimetros,
        int fatorPorcentagemArAConsiderar,
        double vazaoEmLitrosPorSegundoEntrada,
        double vazaoEmLitrosPorSegundoSaida,
        double pressaoMinima,
        double pressaoMaxima,
        int quantasVezesDeveFaltarAguaPorDia,
        int duracaoMinimaEmSegundosDaFaltaDeAgua,
        int duracaoMaximaEmSegundosDaFaltaDeAgua,
        int tempoSimulacaoEmSegundos,
        int atualizarDisplayHidrometroEmSegundos,
        String diretorioSalvarImagens
) { }
