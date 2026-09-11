package com.gestaocarpintaria.domain;

public class Material {
    private String nome;
    private String unidadeMedida;

    public Material(String nome, String unidadeMedida){
        this.nome = nome;
        this.unidadeMedida = unidadeMedida;
    }

    public String getNome() {
        return nome;
    }

    public String getUnidadeMedida(){
        return unidadeMedida;
    }
}
