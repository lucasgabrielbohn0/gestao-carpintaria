package com.gestaocarpintaria.domain;

import java.time.LocalDate;
import java.util.ArrayList;

public class Orcamento {
    public Cliente cliente;
    public ArrayList<Servico> servicos;
    public ArrayList<OrcamentoMaterial> materials;
    public double valorMaoDeObra;
    public String observacao;
    public String statusAtual;
    public LocalDate dataCriacao;
    public double valorTotal;

    public Orcamento(Cliente cliente, String observacao) {
        this.cliente = cliente;
        this.observacao = observacao;
        this.dataCriacao = LocalDate.now();
        this.statusAtual = "Rascunho";
        this.servicos = new ArrayList<>();
        this.materials = new ArrayList<>();
    }

    public Double calculaValorTotal() {
        double valorTotalMateriais = 0;
        for (int i = 0; i < materials.size(); i++) {
            valorTotalMateriais += materials.get(i).quantidade * materials.get(i).precoUnitario;
        }
        double valorTotal = valorTotalMateriais + valorMaoDeObra;
        return valorTotal;
    }

    public int quantidadeServico() {
        return servicos.size();
    }

    public void removerServico(int indiceServico) {
        servicos.remove(indiceServico);
    }

    public int quantidadeMaterial() {
        return materials.size();
    }

    public void removerMaterial(int indiceMaterial){
        materials.remove(indiceMaterial);
    }

}
