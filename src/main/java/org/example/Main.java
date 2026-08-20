package org.example;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        VendaDAO dao = new VendaDAO();

        int opcao = -1;

        while (opcao != 0){
            System.out.println("\n=== Sistema de Vendas ===");
            System.out.println("[1] Cadastrar Venda");
            System.out.println("[2] Listar Vendas");
            System.out.println("[3] Exportar para CSV");
            System.out.println("[4] Exportar para JSON");
            System.out.println("[0] Sair");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao){
                case 1 -> {
                    System.out.println("Nome do Produto: ");
                    String produto = scanner.nextLine();
                    System.out.println("Categoria (ex: Eletrônicos, Livros, Roupas): ");
                    String categoria = scanner.nextLine();
                    System.out.println("Valor Unitário (ex: 49,99): ");
                    double valor = scanner.nextDouble();
                    System.out.println("Quantidade: ");
                    int quantidade = scanner.nextInt();

                    dao.salvar(new Venda(produto, categoria, valor, quantidade));
                }
                case 2 -> {
                    List<Venda> vendas = dao.listarTodas();
                    System.out.println("\n--- Vendas Registradas ---");
                    vendas.forEach(v -> System.out.printf("[%d] %s (%s) - Qtd: %d - Preço: R$ %.2f - Total: R$ %.2f\n",
                            v.getId(), v.getProduto(), v.getCategoria(), v.getQuantidade(), v.getValorUnitario(), v.getValorTotal()));
                }
                case 3 -> {
                   List<Venda> vendas = dao.listarTodas();
                   ExportadorCSV.exportar(vendas, "vendas.csv");
                }
                case 4 ->{
                    List<Venda> vendas = dao.listarTodas();
                    ExportadorJSON.exportar(vendas, "vendas.json");
                }
                case 0 -> System.out.println("Encerrando...");
                default -> System.out.println("Opção inválida!");
                }
            }
        scanner.close();
        }

    }
