package com.gestaocarpintaria;

import com.gestaocarpintaria.domain.*;
import com.gestaocarpintaria.repository.ClienteRepository;
import com.gestaocarpintaria.repository.OrcamentoRepository;
import com.gestaocarpintaria.ui.ClienteMenu;
import com.gestaocarpintaria.ui.MenuPrincipal;
import com.gestaocarpintaria.ui.OrcamentoMenu;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ClienteRepository clienteRepository = new ClienteRepository();
        OrcamentoRepository orcamentoRepository = new OrcamentoRepository();
        ClienteMenu clienteMenu = new ClienteMenu(scanner, clienteRepository);
        OrcamentoMenu orcamentoMenu = new OrcamentoMenu(scanner, orcamentoRepository, clienteRepository);
        MenuPrincipal menuPrincipal = new MenuPrincipal(scanner, clienteMenu, orcamentoMenu);

        menuPrincipal.executar();
        scanner.close();

    }
}



