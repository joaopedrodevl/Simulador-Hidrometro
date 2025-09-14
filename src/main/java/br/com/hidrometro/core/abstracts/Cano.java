package br.com.hidrometro.core.abstracts;

import br.com.hidrometro.utils.TipoFluido;

public abstract class Cano {
    private TipoFluido tipoFluido;
    private final double diametroMM;
    private double vazao;
    private double pressao;

    public Cano(TipoFluido tipoFluido, double diametroMM, double vazao, double pressao) throws Exception {
        this.tipoFluido = tipoFluido;
        this.diametroMM = validaInput(diametroMM, "Diâmetro MM");
        this.vazao = validaVazao(vazao);
        this.pressao = validaInput(pressao, "Pressão");
    }

    private double validaInput(double input, String fieldName) throws Exception {
        if  (input < 0) {
            throw new Exception("Valor do campo: " + fieldName + " não pode ser menor que 0.");
        }

        return input;
    }

    private double validaVazao(double vazao) throws Exception {
        if (vazao < 0) return 0;
        if (vazao > 100) return 100.0;
        return vazao;
    }

    public double getVazao() {
        return vazao;
    }

    public double getRaioEmMetros() {
        return this.getDiametroCanoEmMetros() / 2.0;
    }

    public double getDiametroCanoEmMetros() {
        return this.diametroMM / 1000.0;
    }

    public TipoFluido getTipoFluido() {
        return tipoFluido;
    }

    public void setTipoFluido(TipoFluido tipoFluido) {
        this.tipoFluido = tipoFluido;
    }

    public double getPressao() {
        return this.pressao;
    }

    public void setVazao(double vazao) throws Exception {
        this.vazao = validaVazao(vazao);
    }

    public void setPressao(double pressao) {
        this.pressao = pressao;
    }
}
