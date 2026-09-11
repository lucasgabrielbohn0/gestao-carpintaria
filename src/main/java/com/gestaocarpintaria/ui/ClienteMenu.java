package com.gestaocarpintaria.ui;

import com.gestaocarpintaria.domain.Cliente;
import com.gestaocarpintaria.repository.ClienteRepository;
import com.gestaocarpintaria.service.ClienteService;

import java.util.Scanner;

public class ClienteMenu {
    private Scanner scanner;
    private ClienteRepository clienteRepository;
    private ClienteService clienteService;

    public ClienteMenu(Scanner scanner, ClienteRepository clienteRepository, ClienteService clienteService) {
        this.scanner = scanner;
        this.clienteRepository = clienteRepository;
        this.clienteService = clienteService;
    }

    public void cadastrarCliente() {
        System.out.println("Digite o seu Nome: ");
        String nome = scanner.nextLine();
        while (!clienteService.validarNome(nome)) {
            System.out.println("Nome invalido! tente novamente");
            nome = scanner.nextLine();
        }

        System.out.println("Digite o seu Telefone: ");
        String numeroTelefone = scanner.nextLine();
        while (!clienteService.validarTelefone(numeroTelefone)) {
            System.out.println("Telefone invalido! tente novamente!");
            numeroTelefone = scanner.nextLine();
        }

        System.out.println("Digite o seu Email: (opcional) ");
        String email = scanner.nextLine();

        Cliente cliente = new Cliente(nome, email, numeroTelefone);

        clienteRepository.salvar(cliente);

        System.out.println("Cliente Cadastrado com Sucesso! ");
    }

    public void listarClientes() {
        if (clienteRepository.estaVazio()) {
            System.out.println("Ainda nao possuem clientes cadastrados");
        } else {
            System.out.println("====Clientes Cadastrados====\n");

            for (int i = 0; i < clienteRepository.sizeClientes(); i++){
                System.out.println("\nNome: " + clienteRepository.buscarPorIndice(i).getNome());
                System.out.println("Email: " + clienteRepository.buscarPorIndice(i).getEmail());
                System.out.println("Telefone: " + clienteRepository.buscarPorIndice(i).getNumeroTelefone());
            }
        }
    }

    public void removerCliente() {
        int numeroClienteRemover;
        int indiceClienteRemover;
        if (clienteRepository.estaVazio()) {
            System.out.println("Ainda nao possuem clientes cadastrados");
        } else {
            System.out.println("Qual Cliente Voce Deseja Remover?");
            for (int i = 0; i < clienteRepository.sizeClientes(); i++) {
                System.out.println((i + 1) + " - " + clienteRepository.buscarPorIndice(i).getNome());
            }

            numeroClienteRemover = scanner.nextInt();
            scanner.nextLine();
            indiceClienteRemover = numeroClienteRemover - 1;
            if ((numeroClienteRemover > clienteRepository.sizeClientes()) || (numeroClienteRemover <= 0)) {
                System.out.println("\nselecione um cliente valido");
            } else {
                Cliente clienteRemover = clienteRepository.buscarPorIndice(indiceClienteRemover);
                if (clienteService.clientePossuiOrcamento(clienteRemover)){
                    System.out.println("Não é possiver remover clientes ligados a orçamentos");
                    return;
                }
                clienteRepository.remover(indiceClienteRemover);
                System.out.println("\nCliente removido com sucesso!\n");
            }
        }
    }

    public void editarCliente() {
        int numeroClienteEditar;
        int indiceClienteEditar;
        if (clienteRepository.estaVazio()) {
            System.out.println("Ainda nao possuem clientes cadastrados");
        } else {
            System.out.println("Qual Cliente Voce Deseja Editar?");
            for (int i = 0; i < clienteRepository.sizeClientes(); i++) {
                System.out.println((i + 1) + " - " + clienteRepository.buscarPorIndice(i).getNome());
            }
            numeroClienteEditar = scanner.nextInt();
            scanner.nextLine();
            indiceClienteEditar = numeroClienteEditar - 1;
            if ((numeroClienteEditar > clienteRepository.sizeClientes()) || (numeroClienteEditar <= 0)) {
                System.out.println("\nselecione um cliente valido");

            } else {
                Cliente clienteEscolhidoEditar = clienteRepository.buscarPorIndice(indiceClienteEditar);
                System.out.println("Digite o novo nome: ");
                String novoNome = scanner.nextLine();
                while (!clienteService.validarNome(novoNome)) {
                    System.out.println("Nome invalido! tente novamente:");
                    novoNome = scanner.nextLine();
                }
                clienteEscolhidoEditar.alterarNome(novoNome);


                System.out.println("Digite o Novo Telefone: ");
                String novoNumeroTelefone = scanner.nextLine();
                while (!clienteService.validarTelefone(novoNumeroTelefone)) {
                    System.out.println("Numero invalido! tente novamente:");
                    novoNumeroTelefone = scanner.nextLine();
                }

                clienteEscolhidoEditar.alterarTelefone(novoNumeroTelefone);

                System.out.println("Digite o Novo Email: ");
                String novoEmail = scanner.nextLine();
                clienteEscolhidoEditar.setEmail(novoEmail);


                System.out.println("Cliente Editado Com Sucesso");
            }
        }
    }
}
