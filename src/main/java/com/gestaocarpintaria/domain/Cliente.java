package com.gestaocarpintaria.domain;

public class Cliente {
    private String nome;
    private String email;
    private String numeroTelefone;

    public Cliente(String nome, String email, String numeroTelefone){
        this.nome = nome;
        this.email = email;
        this.numeroTelefone = numeroTelefone;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public String getNumeroTelefone() {
        return numeroTelefone;
    }

    public void alterarNome(String nome){
        this.nome = nome;
    }

    public void alterarTelefone(String telefone){
        this.numeroTelefone = telefone;
    }



}

