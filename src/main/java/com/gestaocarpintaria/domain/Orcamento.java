package com.gestaocarpintaria.domain;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;

public class Orcamento {
    private Cliente cliente;
    private ArrayList<Servico> servicos;
    private ArrayList<OrcamentoMaterial> materials;
    private BigDecimal valorMaoDeObra;
    private String observacao;
    private StatusOrcamento statusAtual;
    private LocalDate dataCriacao;

    public Orcamento(Cliente cliente, String observacao) {
        this.cliente = cliente;
        this.observacao = observacao;
        this.dataCriacao = LocalDate.now();
        this.statusAtual = StatusOrcamento.RASCUNHO;
        this.servicos = new ArrayList<>();
        this.materials = new ArrayList<>();
    }

    public BigDecimal calculaValorTotal() {
        BigDecimal valorTotalMateriais = BigDecimal.ZERO;
        for (int i = 0; i < materials.size(); i++) {
            valorTotalMateriais = valorTotalMateriais.add(materials.get(i).calcularSubtotal());
        }
        BigDecimal valorTotal = valorTotalMateriais.add(valorMaoDeObra);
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

    public BigDecimal getValorMaoDeObra() {
        return valorMaoDeObra;
    }

    public void setValorMaoDeObra(BigDecimal valorMaoDeObra) {
        this.valorMaoDeObra = valorMaoDeObra;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public StatusOrcamento getStatusAtual() {
        return statusAtual;
    }

    public void alterarStatus(StatusOrcamento novoStatus) {
        this.statusAtual = novoStatus;
    }

    public LocalDate getDataCriacao() {
        return dataCriacao;
    }

    public Servico buscarIndiceServico(int indice) {
        return servicos.get(indice);
    }

    public void adicionarServico(Servico servico) {
        servicos.add(servico);
    }

    public OrcamentoMaterial buscarIndiceOrcamentoMaterial(int indice) {
        return materials.get(indice);
    }

    public void adicionarOrcamentoMaterial(OrcamentoMaterial orcamentoMaterial) {
        materials.add(orcamentoMaterial);
    }


}
