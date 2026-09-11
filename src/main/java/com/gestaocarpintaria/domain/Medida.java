package com.gestaocarpintaria.domain;

public class Medida {
    private double valor;
    private String unidadeMedida;
    private String descricao;

    public Medida(String descricao, double valor, String unidadeMedida ){
        this.descricao = descricao;
        this.valor = valor;
        this.unidadeMedida = unidadeMedida;
    }

    public double getValor() {
        return valor;
    }

    public String getUnidadeMedida() {
        return unidadeMedida;
    }

    public String getDescricao() {
        return descricao;
    }
}

