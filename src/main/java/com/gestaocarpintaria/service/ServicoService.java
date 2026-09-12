package com.gestaocarpintaria.service;

import com.gestaocarpintaria.domain.Orcamento;
import com.gestaocarpintaria.domain.Servico;

public class ServicoService {
    public boolean removerMedida(Servico servico, int indiceMedida){
        if (servico.quantidadeMedidas() <= 1){
            return false;
        }
        servico.removerMedida(indiceMedida);
        return true;
    }

    public boolean validarTamanhoMedida(double tamanhoMedida){
        if (tamanhoMedida <= 0){
            return false;
        }
        return true;
    }
}
