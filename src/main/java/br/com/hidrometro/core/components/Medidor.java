package br.com.hidrometro.core.components;

import br.com.hidrometro.utils.TipoFluido;

import java.util.Random;

public class Medidor {
    private final int FATOR_AR_PORCENTAGEM;
    private static double pressaoEntradaAnterior = 0.0;

    public Medidor(int FATOR_AR_PORCENTAGEM) {
        this.FATOR_AR_PORCENTAGEM = FATOR_AR_PORCENTAGEM;
    }

    public double calcularPassagemAgua(CanoEntrada canoEntrada, CanoSaida canoSaida) throws Exception {
        if (pressaoEntradaAnterior == 0.0) {
            pressaoEntradaAnterior = canoEntrada.getPressao();
        }

        double pressaoAleatoria = new Random().nextDouble(pressaoEntradaAnterior, canoSaida.getPressao());
        System.out.println("Pressao bar " + pressaoAleatoria);
        double vazaoVolumetrica = ((canoEntrada.getVazao() / 100) * pressaoAleatoria); // l/s

        canoEntrada.setPressao(pressaoAleatoria);
        return canoEntrada.getTipoFluido() == TipoFluido.AGUA ? vazaoVolumetrica : vazaoVolumetrica * (FATOR_AR_PORCENTAGEM / 100.0);
    }
}
