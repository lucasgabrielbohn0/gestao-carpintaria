package com.gestaocarpintaria.domain;

public class OrcamentoMaterial {
    private Material material;
    private double quantidade;
    private double precoUnitario;

    public OrcamentoMaterial(Material material, double quantidade, double precoUnitario){
        this.material = material;
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
    }

    public Material getMaterial(){
        return material;
    }

    public double getQuantidade() {
        return quantidade;
    }

    public double getPrecoUnitario() {
        return precoUnitario;
    }


}
