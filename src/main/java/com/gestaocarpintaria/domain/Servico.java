package com.gestaocarpintaria.domain;

import java.util.ArrayList;

public class Servico {
    public String nome;
    public String descricao;
    public ArrayList<Medida> medidas;

    public Servico(String nome, String descricao){
        this.nome = nome;
        this.descricao = descricao;
        this.medidas = new ArrayList<>();
    }

    public int quantidadeMedidas(){
        return medidas.size();
    }

    public void removerMedida(int indiceMedida){
        medidas.remove(indiceMedida);
    }
 }
