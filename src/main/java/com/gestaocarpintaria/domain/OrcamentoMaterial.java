package com.gestaocarpintaria.domain;

import java.math.BigDecimal;

public class OrcamentoMaterial {
    private Material material;
    private BigDecimal quantidade;
    private BigDecimal precoUnitario;

    public OrcamentoMaterial(Material material, BigDecimal quantidade, BigDecimal precoUnitario){
        this.material = material;
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
    }

    public Material getMaterial(){
        return material;
    }

    public BigDecimal getQuantidade() {
        return quantidade;
    }

    public BigDecimal getPrecoUnitario() {
        return precoUnitario;
    }

    public BigDecimal calcularSubtotal(){
        BigDecimal subtotal = quantidade.multiply(precoUnitario);
        return subtotal;
    }



}
