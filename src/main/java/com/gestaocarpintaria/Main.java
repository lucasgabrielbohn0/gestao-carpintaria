package com.gestaocarpintaria;

import com.gestaocarpintaria.domain.*;
import com.gestaocarpintaria.repository.ClienteRepository;
import com.gestaocarpintaria.repository.OrcamentoRepository;
import com.gestaocarpintaria.service.ClienteService;
import com.gestaocarpintaria.service.OrcamentoService;
import com.gestaocarpintaria.service.ServicoService;
import com.gestaocarpintaria.ui.ClienteMenu;
import com.gestaocarpintaria.ui.MenuPrincipal;
import com.gestaocarpintaria.ui.OrcamentoMenu;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        OrcamentoService orcamentoService = new OrcamentoService();
        OrcamentoRepository orcamentoRepository = new OrcamentoRepository();
        ClienteRepository clienteRepository = new ClienteRepository();
        ServicoService servicoService = new ServicoService();
        OrcamentoMenu orcamentoMenu = new OrcamentoMenu(scanner, orcamentoRepository, clienteRepository, orcamentoService, servicoService );
        ClienteService clienteService = new ClienteService(orcamentoRepository);
        ClienteMenu clienteMenu = new ClienteMenu(scanner, clienteRepository, clienteService);

        MenuPrincipal menuPrincipal = new MenuPrincipal(scanner, clienteMenu, orcamentoMenu);

        menuPrincipal.executar();
        scanner.close();

    }
}



