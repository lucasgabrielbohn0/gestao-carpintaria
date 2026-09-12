package com.gestaocarpintaria.service;

import com.gestaocarpintaria.domain.Orcamento;

import java.math.BigDecimal;

public class OrcamentoService {
    public boolean removerServico(Orcamento orcamento, int indiceServico) {
        if (orcamento.quantidadeServico() <= 1) {
            return false;
        }
        orcamento.removerServico(indiceServico);
        return true;
    }

    public boolean removerMaterial(Orcamento orcamento, int indiceMaterial){
        if (orcamento.quantidadeMaterial() <= 1){
            return false;
        }
        orcamento.removerMaterial(indiceMaterial);
        return true;

    }

    public boolean validarMaoDeObra(BigDecimal valorMaoDeObra){
        if(valorMaoDeObra.compareTo(BigDecimal.ZERO) < 0){
            return false;
        }
        return true;
    }

    public boolean validarQuantidadeMaterial(BigDecimal quantidadeMaterial){
        if (quantidadeMaterial.compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }
        return true;
    }

    public boolean validarPrecoUnitario(BigDecimal precoUnitario ){
        if (precoUnitario.compareTo(BigDecimal.ZERO) < 0){
            return false;
        }
        return true;
    }


}
