package com.gestaocarpintaria.service;

import com.gestaocarpintaria.domain.Orcamento;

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
}
