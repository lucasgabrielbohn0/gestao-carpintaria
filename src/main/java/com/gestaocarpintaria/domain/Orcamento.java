package com.gestaocarpintaria.domain;

import java.time.LocalDate;
import java.util.ArrayList;

public class Orcamento {
    private Cliente cliente;
    private ArrayList<Servico> servicos;
    private ArrayList<OrcamentoMaterial> materials;
    private double valorMaoDeObra;
    private String observacao;
    private String statusAtual;
    private LocalDate dataCriacao;
    private double valorTotal;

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
            valorTotalMateriais += materials.get(i).getQuantidade() * materials.get(i).getPrecoUnitario();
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

    public void removerMaterial(int indiceMaterial) {
        materials.remove(indiceMaterial);
    }

    public Cliente getCliente() {
        return cliente;
    }

    public double getValorMaoDeObra() {
        return valorMaoDeObra;
    }

    public void setValorMaoDeObra(Double valorMaoDeObra) {
        this.valorMaoDeObra = valorMaoDeObra;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public String getStatusAtual() {
        return statusAtual;
    }

    public void setStatusAtual(String statusAtual) {
        this.statusAtual = statusAtual;
    }

    public LocalDate getDataCriacao() {
        return dataCriacao;
    }

    public int sizeServico(){
        return servicos.size();
    }

    public Servico buscarIndiceServico(int indice){
        return servicos.get(indice);
    }

    public void adicionarServico(Servico servico){
         servicos.add(servico);
    }

    public int sizeOrcamentoMaterial(){
        return materials.size();
    }

    public OrcamentoMaterial buscarIndiceOrcamentoMaterial(int indice){
        return materials.get(indice);
    }

    public void adicionarOrcamentoMaterial(OrcamentoMaterial orcamentoMaterial){
        materials.add(orcamentoMaterial);
    }



}
