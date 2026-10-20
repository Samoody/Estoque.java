/*
 * AUTOR: Samuel Kleber
 * Disciplina: Programação Orientada a Objetos com Java
 * Atividade: Sistema de Controle de Estoque
 * Data: 19/10/2026
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Criação de dois objetos independentes.
        Produto produto1 = new Produto();
        Produto produto2 = new Produto();

        System.out.println("===== CADASTRO DE PRODUTOS =====");

        System.out.println("\nProduto 1");
        System.out.print("Nome: ");
        produto1.nome = scanner.nextLine();

        System.out.print("Preço unitário: R$ ");
        produto1.preco = scanner.nextDouble();

        System.out.print("Quantidade inicial: ");
        produto1.quantidade = scanner.nextInt();
        scanner.nextLine();

        System.out.println("\nProduto 2");
        System.out.print("Nome: ");
        produto2.nome = scanner.nextLine();

        System.out.print("Preço unitário: R$ ");
        produto2.preco = scanner.nextDouble();

        System.out.print("Quantidade inicial: ");
        produto2.quantidade = scanner.nextInt();

        System.out.println("\n===== MOVIMENTAÇÃO DO ESTOQUE =====");

        System.out.print("Quantidade para adicionar ao " + produto1.nome + ": ");
        int entrada = scanner.nextInt();
        produto1.adicionarEstoque(entrada);

        System.out.print("Quantidade para retirar do " + produto2.nome + ": ");
        int saida = scanner.nextInt();
        produto2.retirarEstoque(saida);

        System.out.println("\n===== SIMULAÇÃO DE DESCONTO =====");

        System.out.print("Percentual de desconto para " + produto1.nome + ": ");
        double percentual = scanner.nextDouble();
        double precoComDesconto = produto1.simularDesconto(percentual);

        System.out.println("\n===== RESULTADO FINAL =====");

        produto1.exibirInformacoes();
        System.out.printf("Valor total em estoque: R$ %.2f%n", produto1.calcularValorEstoque());
        System.out.printf("Preço com desconto: R$ %.2f%n", precoComDesconto);

        System.out.println();

        produto2.exibirInformacoes();
        System.out.printf("Valor total em estoque: R$ %.2f%n", produto2.calcularValorEstoque());


                scanner.close();
}
}
