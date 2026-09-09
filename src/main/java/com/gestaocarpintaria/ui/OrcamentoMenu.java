package com.gestaocarpintaria.ui;

import com.gestaocarpintaria.domain.*;
import com.gestaocarpintaria.repository.ClienteRepository;
import com.gestaocarpintaria.repository.OrcamentoRepository;
import com.gestaocarpintaria.service.OrcamentoService;
import com.gestaocarpintaria.service.ServicoService;

import java.util.Scanner;

public class OrcamentoMenu {
    private OrcamentoRepository orcamentoRepository;
    private Scanner scanner;
    private ClienteRepository clienteRepository;
    private OrcamentoService orcamentoService;
    private ServicoService servicoService;

    public OrcamentoMenu(Scanner scanner, OrcamentoRepository orcamentoRepository, ClienteRepository clienteRepository, OrcamentoService orcamentoService, ServicoService servicoService) {
        this.scanner = scanner;
        this.orcamentoRepository = orcamentoRepository;
        this.clienteRepository = clienteRepository;
        this.orcamentoService = orcamentoService;
        this.servicoService = servicoService;

    }

    public void listarOrcamento() {
        if (orcamentoRepository.listarTodos().isEmpty()) {
            System.out.println("ainda nao possuem orçamentos cadastrados");
        } else {
            for (int i = 0; i < orcamentoRepository.listarTodos().size(); i++) {
                System.out.println((i + 1) + " - " + "Cliente: " + orcamentoRepository.buscarPorIndice(i).cliente.nome + " | " + orcamentoRepository.buscarPorIndice(i).observacao);
            }
            int numeroOrcamentoEscolhido = scanner.nextInt();
            scanner.nextLine();
            int indiceOrcamentoEscolhido = numeroOrcamentoEscolhido - 1;
            if (numeroOrcamentoEscolhido > orcamentoRepository.listarTodos().size() || numeroOrcamentoEscolhido <= 0) {
                System.out.println("Orçamento Invalido");
            } else {
                Orcamento orcamentoEscolhido = orcamentoRepository.buscarPorIndice(indiceOrcamentoEscolhido);
                System.out.println("Nome do cliente: " + orcamentoEscolhido.cliente.nome);
                System.out.println("Observaçao do serviço: " + orcamentoEscolhido.observacao + "\n");

                System.out.println("=======SERVIÇOS=======");

                for (int i = 0; i < orcamentoEscolhido.servicos.size(); i++) {

                    System.out.println("\n--- Serviço " + (i + 1) + " ---");
                    System.out.println("Nome: " + orcamentoEscolhido.servicos.get(i).nome);
                    System.out.println("Descrição: " + orcamentoEscolhido.servicos.get(i).descricao);

                    System.out.println("Medidas:");

                    for (int j = 0; j < orcamentoEscolhido.servicos.get(i).medidas.size(); j++) {
                        System.out.println("- " +
                                orcamentoEscolhido.servicos.get(i).medidas.get(j).descricao + ": " +
                                orcamentoEscolhido.servicos.get(i).medidas.get(j).valor + " " +
                                orcamentoEscolhido.servicos.get(i).medidas.get(j).unidadeMedida
                        );
                    }
                }
                System.out.println("\n===MATERIAIS===");
                for (int i = 0; i < orcamentoEscolhido.materials.size(); i++) {
                    System.out.println("Material: " + orcamentoEscolhido.materials.get(i).material.nome + " " +
                            orcamentoEscolhido.materials.get(i).quantidade + " " +
                            orcamentoEscolhido.materials.get(i).material.unidadeMedida + " R$ " +
                            orcamentoEscolhido.materials.get(i).precoUnitario);
                }

                System.out.println("\n===STATUS ATUAL===");
                System.out.println(orcamentoEscolhido.statusAtual);

                System.out.println("\n===VALOR MÃO DE OBRA===");
                System.out.println("O valor da mão de obra é: R$ " + orcamentoEscolhido.valorMaoDeObra);

                System.out.println("\n===DATA DE CRIAÇÃO===");
                System.out.println("O orçamento foi criado em: " + orcamentoEscolhido.dataCriacao + "\n");

                System.out.println("\n===VALOR TOTAL DO ORÇAMENTO===");
                System.out.println("O valor total ficou: R$ " + orcamentoEscolhido.calculaValorTotal());
            }
        }
    }

    public void removerOrcamento() {
        int numeroOrcamentoRemover;
        int indiceOrcamentoRemover;
        if (orcamentoRepository.listarTodos().isEmpty()) {
            System.out.println("Ainda nao possuem orçamentos cadastrados!");
        } else {
            System.out.println("Qual orçamento voce deseja remover?\n");
            for (int i = 0; i < orcamentoRepository.listarTodos().size(); i++) {
                System.out.println((i + 1) + " - " + "Cliente: " + orcamentoRepository.buscarPorIndice(i).cliente.nome + " | " + orcamentoRepository.buscarPorIndice(i).observacao);
            }
            numeroOrcamentoRemover = scanner.nextInt();
            scanner.nextLine();
            indiceOrcamentoRemover = numeroOrcamentoRemover - 1;
            if (numeroOrcamentoRemover > orcamentoRepository.listarTodos().size() || numeroOrcamentoRemover <= 0) {
                System.out.println("digite um numero valido");
            } else {
                orcamentoRepository.remover(indiceOrcamentoRemover);
                System.out.println("orçamento removido com sucesso!");
            }
        }
    }

    public void editarOrcamento() {
        int numeroOrcamentoEditar;
        int indiceOrcamentoEditar;
        if (orcamentoRepository.listarTodos().isEmpty()) {
            System.out.println("Ainda não possuem Orçamentos cadastrados!");
        } else {
            System.out.println("Qual orçamento voce deseja editar?\n");
            for (int i = 0; i < orcamentoRepository.listarTodos().size(); i++) {
                System.out.println((i + 1) + " - " + "Cliente: " + orcamentoRepository.buscarPorIndice(i).cliente.nome + " | " + orcamentoRepository.buscarPorIndice(i).observacao);
            }
            numeroOrcamentoEditar = scanner.nextInt();
            scanner.nextLine();
            indiceOrcamentoEditar = numeroOrcamentoEditar - 1;
            if (numeroOrcamentoEditar > orcamentoRepository.listarTodos().size() || numeroOrcamentoEditar <= 0) {
                System.out.println("Numero invalido");
            } else {
                Orcamento orcamentoEditar = orcamentoRepository.buscarPorIndice(indiceOrcamentoEditar);
                int opcaoEditar;
                do {
                    System.out.println("\n===O QUE VOCE DESEJA EDITAR?===\n");
                    System.out.println("1 - Serviço");
                    System.out.println("2 - Medida ");
                    System.out.println("3 - Material ");
                    System.out.println("4 - Observaçao ");
                    System.out.println("5 - Valor Mao De Obra ");
                    System.out.println("6 - Status ");
                    System.out.println("0 - Voltar");
                    opcaoEditar = scanner.nextInt();
                    scanner.nextLine();

                    switch (opcaoEditar) {
                        case 1:
                            System.out.println("1 - Adicionar Serviço");
                            System.out.println("2 - Remover Serviço");
                            System.out.println("0 - Voltar");
                            int opcaoEditarServico = scanner.nextInt();
                            scanner.nextLine();

                            switch (opcaoEditarServico) {

                                case 1:
                                    System.out.println("===SERVIÇO===\n");

                                    System.out.println("Adicione o nome do serviço");
                                    String servicoNome = scanner.nextLine();

                                    System.out.println("Adicione a descriçao do serviço");
                                    String servicoDescricao = scanner.nextLine();

                                    Servico servico = new Servico(servicoNome, servicoDescricao);

                                    orcamentoEditar.servicos.add(servico);

                                    System.out.println("serviço adicionado com sucesso!");
                                    break;

                                case 2:
                                    int numeroServicoRemover;

                                    for (int i = 0; i < orcamentoEditar.servicos.size(); i++) {
                                        System.out.println((i + 1) + " - " + "Serviço: " + orcamentoEditar.servicos.get(i).nome);
                                    }
                                    numeroServicoRemover = scanner.nextInt();
                                    scanner.nextLine();

                                    if (numeroServicoRemover > orcamentoEditar.servicos.size() || numeroServicoRemover <= 0) {
                                        System.out.println("Numero invalido");
                                    } else {
                                        int indiceServicoRemover;
                                        indiceServicoRemover = numeroServicoRemover - 1;
                                        boolean remover = orcamentoService.removerServico(orcamentoEditar, indiceServicoRemover);
                                        if (remover) {
                                            System.out.println("Serviço removido com sucesso!");
                                        } else {
                                            System.out.println("Não é possivel remover o unico serviço cadastrado");
                                        }
                                    }
                                    break;

                                case 0:
                                    System.out.println("Voltando..");
                                    break;

                                default:
                                    System.out.println("opçao invalida");
                            }
                            break;

                        case 2:

                            System.out.println("Escolha o serviço para editar as medidas");
                            int numeroServicoEditar;
                            int indiceServicoEditar;
                            for (int i = 0; i < orcamentoEditar.servicos.size(); i++) {
                                System.out.println((i + 1) + " - " + "Serviço: " + orcamentoEditar.servicos.get(i).nome);

                            }
                            numeroServicoEditar = scanner.nextInt();
                            scanner.nextLine();
                            if (numeroServicoEditar > orcamentoEditar.servicos.size() || numeroServicoEditar <= 0) {
                                System.out.println("numero invalido");
                            } else {
                                indiceServicoEditar = numeroServicoEditar - 1;
                                Servico servicoEditar = orcamentoEditar.servicos.get(indiceServicoEditar);

                                System.out.println("1 - Adicionar Medida");
                                System.out.println("2 - Remover Medida");
                                System.out.println("0 - Voltar");
                                int opcaoEditarMedida = scanner.nextInt();
                                scanner.nextLine();

                                switch (opcaoEditarMedida) {
                                    case 1:
                                        System.out.println("Adicione a descriçao da medida");
                                        String medidaDescricao = scanner.nextLine();

                                        System.out.println("Digite o tamanho da medida");
                                        double valor = scanner.nextDouble();
                                        scanner.nextLine();

                                        System.out.println("Adicione a unidade de medida");
                                        String unidadeMedida = scanner.nextLine();

                                        Medida medida = new Medida(medidaDescricao, valor, unidadeMedida);

                                        servicoEditar.medidas.add(medida);

                                        System.out.println("Medida cadastrada com sucesso!");
                                        break;

                                    case 2:
                                        int numeroMedidaRemover;

                                        for (int i = 0; i < servicoEditar.medidas.size(); i++) {
                                            System.out.println((i + 1) + " - " + "Medida: " + servicoEditar.medidas.get(i).descricao);
                                        }
                                        numeroMedidaRemover = scanner.nextInt();
                                        scanner.nextLine();
                                        if (numeroMedidaRemover > servicoEditar.medidas.size() || numeroMedidaRemover <= 0) {
                                            System.out.println("numero invalido");
                                        } else {
                                            int indiceMedidaRemover;
                                            indiceMedidaRemover = numeroMedidaRemover - 1;
                                            boolean remover = servicoService.removerMedida(servicoEditar, indiceMedidaRemover);
                                            if (remover) {
                                                System.out.println("Medida removida com sucesso!");
                                            } else {
                                                System.out.println("Não é possivel remover a unica medida cadastrada");
                                            }
                                        }
                                        break;

                                    case 0:
                                        System.out.println("saindo..");
                                        break;

                                    default:
                                        System.out.println("opçao invalida");
                                }

                            }
                            break;

                        case 3:
                            System.out.println("1 - Adicionar Material");
                            System.out.println("2 - Remover Material");
                            System.out.println("0 - Voltar");
                            int opcaoEditarMaterial = scanner.nextInt();
                            scanner.nextLine();
                            switch (opcaoEditarMaterial) {
                                case 1:
                                    System.out.println("Nome do material:");
                                    String nomeMaterial = scanner.nextLine();

                                    System.out.println("Digite a unidade de medida deste material:");
                                    String unidadeMedidaMaterial = scanner.nextLine();

                                    Material material = new Material(nomeMaterial, unidadeMedidaMaterial);

                                    System.out.println("Digite a quantidade deste material:");
                                    double quantidadeMaterial = scanner.nextDouble();
                                    scanner.nextLine();

                                    System.out.println("Digite o preço unitario deste material:");
                                    double precoUnitarioMaterial = scanner.nextDouble();
                                    scanner.nextLine();

                                    OrcamentoMaterial orcamentoMaterial = new OrcamentoMaterial(material, quantidadeMaterial, precoUnitarioMaterial);

                                    orcamentoEditar.materials.add(orcamentoMaterial);

                                    System.out.println("Material Adicionado com Sucesso!");
                                    break;

                                case 2:
                                        int numeroMaterialRemover;

                                        for (int i = 0; i < orcamentoEditar.materials.size(); i++) {
                                            System.out.println((i + 1) + " - " + "Material: " + orcamentoEditar.materials.get(i).material.nome);
                                        }
                                        numeroMaterialRemover = scanner.nextInt();
                                        scanner.nextLine();

                                        if (numeroMaterialRemover > orcamentoEditar.materials.size() || numeroMaterialRemover <= 0) {
                                            System.out.println("numero invalido");
                                        } else {
                                            int indiceMaterialRemover;
                                            indiceMaterialRemover = numeroMaterialRemover - 1;
                                            boolean remover = orcamentoService.removerMaterial(orcamentoEditar, indiceMaterialRemover);
                                            if (remover){
                                                System.out.println("Material removido com sucesso!");
                                            } else {
                                                System.out.println("Não é possivel remover o unico material cadastrado!");
                                            }
                                        }
                                    break;

                                case 0:
                                    System.out.println("voltando..");
                                    break;

                                default:
                                    System.out.println("opção inválida");

                            }
                            break;

                        case 4:
                            System.out.println("Digite a nova observação");
                            String novaObservacao = scanner.nextLine();

                            orcamentoEditar.observacao = novaObservacao;

                            System.out.println("Observaçao atualizada com sucesso!");
                            break;

                        case 5:
                            System.out.println("Digite o novo valor da mão de obra");
                            double novoValorMaoDeObra = scanner.nextDouble();
                            scanner.nextLine();

                            orcamentoEditar.valorMaoDeObra = novoValorMaoDeObra;

                            System.out.println("Valor da mão de obra atualizado com sucesso");
                            break;

                        case 6:
                            System.out.println("Digite o novo Status do orçamento");
                            String novoStatus = scanner.nextLine();

                            orcamentoEditar.statusAtual = novoStatus;

                            System.out.println("Novo Status atualizado com sucesso!");
                            break;

                        case 0:
                            System.out.println("saindo...");
                            break;

                        default:
                            System.out.println("Opçao invalida");
                    }
                } while (opcaoEditar != 0);
            }
        }
    }

    public void cadastrarOrcamento() {
        if (clienteRepository.listarTodos().isEmpty()) {
            System.out.println("ainda nao possui clientes cadastrados");
        } else {

            System.out.println("====ESCOLHA O CLIENTE DO ORÇAMENTO====\n");

            for (int i = 0; i < clienteRepository.listarTodos().size(); i++) {
                System.out.println((i + 1) + " - " + clienteRepository.listarTodos().get(i).nome);
            }
            int numeroClienteEscolhido = scanner.nextInt();
            scanner.nextLine();
            if (numeroClienteEscolhido > clienteRepository.listarTodos().size() || numeroClienteEscolhido <= 0) {
                System.out.println("cliente invalido");
            } else {
                Cliente clienteEscolhido = clienteRepository.buscarPorIndice(numeroClienteEscolhido - 1);
                System.out.println(clienteEscolhido.nome);

                System.out.println("\nObservaçao do orçamento:");
                String observacaoOrcamento = scanner.nextLine();

                Orcamento orcamento = new Orcamento(clienteEscolhido, observacaoOrcamento);

                System.out.println("===SERVIÇO===\n");

                System.out.println("Adicione o Serviço:");
                String servicoNome = scanner.nextLine();

                System.out.println("Descriçao do servico:");
                String servicoDescricao = scanner.nextLine();

                Servico servico = new Servico(servicoNome, servicoDescricao);
                orcamento.servicos.add(servico);

                System.out.println("\nServiço cadastrado!\n");

                System.out.println("===ADICIONE AS MEDIDAS===\n");

                int infoMedida;

                do {
                    System.out.println("Adicione a descriçao da medida");
                    String medidaDescricao = scanner.nextLine();

                    System.out.println("Digite o tamanho da medida");
                    double valor = scanner.nextDouble();
                    scanner.nextLine();

                    System.out.println("Adicione a unidade de medida");
                    String unidadeMedida = scanner.nextLine();

                    Medida medida = new Medida(medidaDescricao, valor, unidadeMedida);

                    servico.medidas.add(medida);

                    System.out.println("Deseja adicionar mais alguma medida?");
                    System.out.println("1 - sim");
                    System.out.println("2 - não");
                    infoMedida = scanner.nextInt();
                    scanner.nextLine();
                    while (infoMedida < 1 || infoMedida > 2) {
                        System.out.println("numero invalido! digite novamente: ");
                        infoMedida = scanner.nextInt();
                        scanner.nextLine();
                    }
                } while (infoMedida == 1);


                System.out.println("\n===ADICIONE OS MATERIAIS===\n");

                int infoMaterial;
                do {
                    System.out.println("Nome do material:");
                    String nomeMaterial = scanner.nextLine();

                    System.out.println("Digite a unidade de medida deste material:");
                    String unidadeMedidaMaterial = scanner.nextLine();

                    Material material = new Material(nomeMaterial, unidadeMedidaMaterial);

                    System.out.println("Digite a quantidade deste material:");
                    double quantidadeMaterial = scanner.nextDouble();
                    scanner.nextLine();

                    System.out.println("Digite o preço unitario deste material:");
                    double precoUnitarioMaterial = scanner.nextDouble();
                    scanner.nextLine();

                    OrcamentoMaterial orcamentoMaterial = new OrcamentoMaterial(material, quantidadeMaterial, precoUnitarioMaterial);

                    orcamento.materials.add(orcamentoMaterial);

                    System.out.println("Deseja adicionar mais algum Material?");
                    System.out.println("1 - sim");
                    System.out.println("2 - não");
                    infoMaterial = scanner.nextInt();
                    scanner.nextLine();
                    while (infoMaterial < 1 || infoMaterial > 2) {
                        System.out.println("numero invalido! digite novamente: ");
                        infoMaterial = scanner.nextInt();
                        scanner.nextLine();
                    }
                } while (infoMaterial == 1);

                System.out.println("\n===ADICIONE O VALOR DA MÃO DE OBRA===");
                double valorMaoDeObra = scanner.nextDouble();
                scanner.nextLine();
                orcamento.valorMaoDeObra = valorMaoDeObra;

                orcamentoRepository.salvar(orcamento);

                System.out.println("orçamento cadastrado com sucesso!");
            }
        }
    }
}
