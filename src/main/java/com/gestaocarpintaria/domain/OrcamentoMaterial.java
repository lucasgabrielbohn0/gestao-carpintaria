package com.gestaocarpintaria.domain;

public class OrcamentoMaterial {
    public Material material;
    public double quantidade;
    public double precoUnitario;

    public OrcamentoMaterial(Material material, double quantidade, double precoUnitario){
        this.material = material;
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
    }
}
