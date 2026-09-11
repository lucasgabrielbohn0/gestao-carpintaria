package com.gestaocarpintaria.repository;

import com.gestaocarpintaria.domain.Orcamento;

import java.util.ArrayList;

public class OrcamentoRepository {
    private ArrayList<Orcamento> orcamentos = new ArrayList<>();

    public void salvar(Orcamento orcamento) {
        orcamentos.add(orcamento);
    }

    public Orcamento buscarPorIndice(int indice) {
        return orcamentos.get(indice);
    }

    public void remover(int indice) {
        orcamentos.remove(indice);
    }

    public boolean estaVazio() {
        return orcamentos.isEmpty();
    }

    public int sizeOrcamento(){
        return orcamentos.size();
    }


}
