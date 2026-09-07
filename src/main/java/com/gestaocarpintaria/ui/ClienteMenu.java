package com.gestaocarpintaria.ui;

import com.gestaocarpintaria.domain.Cliente;
import com.gestaocarpintaria.repository.ClienteRepository;

import java.util.Scanner;

public class ClienteMenu {
    private Scanner scanner;
    private ClienteRepository clienteRepository;

    public ClienteMenu(Scanner scanner, ClienteRepository clienteRepository) {
        this.scanner = scanner;
        this.clienteRepository = clienteRepository;
    }

    public void cadastrarCliente() {
        System.out.println("Digite o seu Nome: ");
        String nome = scanner.nextLine();

        System.out.println("Digite o seu Email: ");
        String email = scanner.nextLine();

        System.out.println("Digite o seu Telefone: ");
        String numeroTelefone = scanner.nextLine();

        Cliente cliente = new Cliente(nome, email, numeroTelefone);

        clienteRepository.salvar(cliente);

        System.out.println("Cliente Cadastrado com Sucesso! ");
    }

    public void listarClientes() {
        if (clienteRepository.listarTodos().isEmpty()) {
            System.out.println("Ainda nao possuem clientes cadastrados");
        } else {
            System.out.println("====Clientes Cadastrados====\n");
            for (Cliente cliente1 : clienteRepository.listarTodos()) {
                System.out.println("\nNome: " + cliente1.nome);
                System.out.println("Email: " + cliente1.email);
                System.out.println("Telefone: " + cliente1.numeroTelefone);
            }
        }
    }

    public void removerCliente() {
        int numeroClienteRemover;
        int indiceClienteRemover;
        if (clienteRepository.listarTodos().isEmpty()) {
            System.out.println("Ainda nao possuem clientes cadastrados");
        } else {
            System.out.println("Qual Cliente Voce Deseja Remover?");
            for (int i = 0; i < clienteRepository.listarTodos().size(); i++) {
                System.out.println((i + 1) + " - " + clienteRepository.listarTodos().get(i).nome);
            }

            numeroClienteRemover = scanner.nextInt();
            scanner.nextLine();
            indiceClienteRemover = numeroClienteRemover - 1;
            if ((numeroClienteRemover > clienteRepository.listarTodos().size()) || (numeroClienteRemover <= 0)) {
                System.out.println("\nselecione um cliente valido");
            } else {
                clienteRepository.remover(indiceClienteRemover);
                System.out.println("\nCliente Removido\n");
            }
        }
    }

    public void editarCliente() {
        int numeroClienteEditar;
        int indiceClienteEditar;
        if (clienteRepository.listarTodos().isEmpty()) {
            System.out.println("Ainda nao possuem clientes cadastrados");
        } else {
            System.out.println("Qual Cliente Voce Deseja Editar?");
            for (int i = 0; i < clienteRepository.listarTodos().size(); i++) {
                System.out.println((i + 1) + " - " + clienteRepository.listarTodos().get(i).nome);
            }
            numeroClienteEditar = scanner.nextInt();
            scanner.nextLine();
            indiceClienteEditar = numeroClienteEditar - 1;
            if ((numeroClienteEditar > clienteRepository.listarTodos().size()) || (numeroClienteEditar <= 0)) {
                System.out.println("\nselecione um cliente valido");

            } else {
                Cliente clienteEscolhidoEditar = clienteRepository.buscarPorIndice(indiceClienteEditar);

                System.out.println("Digite o Novo Nome: ");
                clienteEscolhidoEditar.nome = scanner.nextLine();

                System.out.println("Digite o Novo Email: ");
                clienteEscolhidoEditar.email = scanner.nextLine();

                System.out.println("Digite o Novo Telefone: ");
                clienteEscolhidoEditar.numeroTelefone = scanner.nextLine();

                System.out.println("Cliente Editado Com Sucesso");
            }
        }
    }
}
