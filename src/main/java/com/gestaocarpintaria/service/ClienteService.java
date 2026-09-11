package com.gestaocarpintaria.service;

import com.gestaocarpintaria.domain.Cliente;
import com.gestaocarpintaria.domain.Orcamento;
import com.gestaocarpintaria.repository.OrcamentoRepository;

public class ClienteService {
    private OrcamentoRepository orcamentoRepository;

    public ClienteService(OrcamentoRepository orcamentoRepository) {
        this.orcamentoRepository = orcamentoRepository;
    }

    public boolean validarNome(String nome) {
        if (nome.isBlank()) {
            return false;
        } else {
            return true;
        }
    }

    public boolean validarTelefone(String numeroTelefone) {
        if (numeroTelefone.isBlank() || !numeroTelefone.matches("\\d+") || numeroTelefone.length() != 11) {
            return false;
        }
        return true;
    }

    public boolean clientePossuiOrcamento(Cliente cliente) {
        for (int i = 0; i < orcamentoRepository.sizeOrcamento(); i++) {
            Orcamento orcamento = orcamentoRepository.buscarPorIndice(i);
            if (orcamento.getCliente() == cliente) {
                return true;
            }
        }
        return false;
    }

}

