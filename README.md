# Sistema de Gestão de Orçamentos

Sistema de gestão de orçamentos para carpintaria desenvolvido em **Java** durante meus estudos de programação.

O principal objetivo deste projeto é colocar em prática os conceitos que estou aprendendo e acompanhar minha evolução como desenvolvedor, construindo o sistema de forma incremental conforme novos problemas e necessidades aparecem.

## Sobre o projeto

O sistema funciona atualmente pelo terminal e permite gerenciar clientes e orçamentos de serviços de carpintaria.

Durante o desenvolvimento, estou utilizando o projeto para praticar conceitos como:

* Orientação a Objetos
* Classes e objetos
* Construtores
* Métodos
* ArrayList
* Composição de objetos
* Organização de responsabilidades
* Repository
* Maven
* Git e GitHub

## Funcionalidades atuais

### Clientes

* Cadastrar cliente
* Listar clientes
* Editar cliente
* Remover cliente

### Orçamentos

* Cadastrar orçamento
* Vincular orçamento a um cliente
* Adicionar serviços
* Adicionar múltiplas medidas
* Adicionar múltiplos materiais
* Informar valor da mão de obra
* Calcular o valor total do orçamento
* Visualizar orçamentos
* Remover orçamentos

## Estrutura atual

O projeto está começando a ser separado por responsabilidades.

### `domain`

Contém as classes que representam os objetos principais do sistema, como:

* Cliente
* Orcamento
* Servico
* Material
* Medida
* OrcamentoMaterial

### `repository`

Responsável atualmente pelo armazenamento e acesso aos clientes e orçamentos em memória.

O projeto ainda não utiliza banco de dados, portanto os dados são perdidos quando o programa é encerrado.

## Tecnologias

* Java 21
* Maven
* IntelliJ IDEA
* Git
* GitHub

## Como executar

### Requisitos

É necessário ter instalado:

* Java 21 ou superior
* Uma IDE Java, como IntelliJ IDEA

### Executando o projeto

1. Clone este repositório.
2. Abra o projeto na sua IDE.
3. Aguarde o Maven carregar as dependências e configurações do projeto.
4. Localize a classe `Main`.
5. Execute o método `main`.
6. Utilize o menu exibido no terminal.

## Status

Este projeto está **em desenvolvimento**.

Ele faz parte do meu processo de aprendizagem, então a estrutura e o código serão refatorados e melhorados conforme eu avançar nos estudos.

A ideia não é adicionar tecnologias apenas por adicionar, mas introduzi-las quando surgir uma necessidade real dentro do projeto.

## Próximos passos

Alguns dos próximos assuntos que pretendo aplicar ao projeto são:

* Finalizar o CRUD de orçamentos
* Melhorar a separação de responsabilidades
* Encapsulamento
* Regras de negócio e camada de serviço
* Validações e tratamento de exceções
* Testes automatizados
* Banco de dados
* PostgreSQL
* JDBC
* Spring Boot
* API REST

## Objetivo

Mais do que simplesmente fazer o sistema funcionar, meu objetivo com este projeto é entender **por que o código funciona, como as partes se relacionam e como melhorar sua estrutura conforme o projeto cresce**.
