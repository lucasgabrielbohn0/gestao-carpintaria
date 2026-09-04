package com.gestaocarpintaria.domain;

public class Medida {
    public double valor;
    public String unidadeMedida;
    public String descricao;

    public Medida(String descricao, double valor, String unidadeMedida ){
        this.descricao = descricao;
        this.valor = valor;
        this.unidadeMedida = unidadeMedida;
    }

}

