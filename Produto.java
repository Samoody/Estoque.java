/*
 * AUTOR: Samuel Kleber 
 * Disciplina: Programação Orientada a Objetos com Java
 * Atividade: Sistema de Controle de Estoque
 * Data: 19/10/2026
 */

public class Produto {
    String nome;
    double preco;
    int quantidade;

    // Método sem parâmetros e sem retorno: exibe os dados do produto.
    public void exibirInformacoes() {
        System.out.println("Produto: " + nome);
        System.out.printf("Preço unitário: R$ %.2f%n", preco);
        System.out.println("Quantidade atual: " + quantidade);
    }

    // Método com parâmetro: adiciona unidades ao estoque.
    public void adicionarEstoque(int unidades) {
        if (unidades > 0) {
            quantidade += unidades;
            System.out.println(unidades + " unidade(s) adicionada(s) ao estoque de " + nome + ".");
        } else {
            System.out.println("Erro: a quantidade para adicionar deve ser maior que zero.");
        }
    }

    // Método com parâmetro: retira unidades se houver estoque suficiente.
    public void retirarEstoque(int unidades) {
        if (unidades <= 0) {
            System.out.println("Erro: a quantidade para retirar deve ser maior que zero.");
        } else if (unidades > quantidade) {
            System.out.println("Erro: estoque insuficiente para retirar " + unidades
                    + " unidade(s) de " + nome + ".");
        } else {
            quantidade -= unidades;
            System.out.println(unidades + " unidade(s) retirada(s) do estoque de " + nome + ".");
        }
    }

    // Método com retorno: calcula o valor total das unidades em estoque.
    public double calcularValorEstoque() {
        return preco * quantidade;
    }

    // Método com parâmetro e retorno: simula o desconto sem alterar o preço original.
    public double simularDesconto(double percentual) {
        if (percentual < 0 || percentual > 100) {
            System.out.println("Erro: o desconto deve estar entre 0% e 100%.");
            return preco;
        }

        return preco - (preco * percentual / 100.0);
    }
}
