package com.gestaocarpintaria.repository;

import com.gestaocarpintaria.domain.Cliente;

import java.util.ArrayList;

public class ClienteRepository {
    private ArrayList<Cliente> clientes = new ArrayList<>();

    public void salvar(Cliente cliente) {
        clientes.add(cliente);
    }

    public void remover(int indice){
        clientes.remove(indice);
    }

    public Cliente buscarPorIndice(int indice){
        return clientes.get(indice);
    }

    public boolean estaVazio(){
        return clientes.isEmpty();
    }

    public int sizeClientes(){
        return clientes.size();
    }
}
