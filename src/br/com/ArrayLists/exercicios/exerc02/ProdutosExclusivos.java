/*
AUTOR: Higor do Nascimento Passarela
Data: 27/08/2025
Progama que:
Um banco oferece produtos de investimento exclusivos. Cada investidor pode
ter acesso apenas a um produto único de cada tipo.
Métodos sugeridos:
void adicionarProduto(Set<String> produtos, String nomeProduto)
– adiciona o produto ao conjunto, se não estiver presente.
void exibirProdutos(Set<String> produtos) – exibe todos os produtos adquiridos.
*/

package br.com.ArrayLists.exercicios.exerc02;

import java.util.HashSet;
import java.util.Set;

public class ProdutosExclusivos {
    //Adicionar produto
    public static void adicionarProduto(Set<String> produtos, String nomeProduto) {
        if (produtos.add(nomeProduto)) {
            System.out.println("Produto: " + nomeProduto + " adicionado com sucesso!");
        } else {
            System.out.println("Produto: " + nomeProduto + " já cadastrado!");
        }
    }

    //Exibir produtos
    public static void exibirProdutos(Set<String> produtos) {
        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado!");
        } else {
            System.out.println("Produtos Cadastrados: ");
            for (String produto : produtos) {
                System.out.println("- " + produto);
            }
        }
    }

    public static void main(String[] args) {
        Set<String> produtos = new HashSet<>();

        //Adicionar Produtos
        adicionarProduto(produtos, "Pão");
        adicionarProduto(produtos, "Ovo");
        adicionarProduto(produtos, "Pão");//duplicado

        //exibir
        exibirProdutos(produtos);
    }
}
