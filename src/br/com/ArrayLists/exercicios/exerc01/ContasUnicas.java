/*
AUTOR: Higor do Nascimento Passarela
Data: 27/08/2025
Progama que:
Um banco precisa armazenar os números das contas bancárias dos clientes, garantindo que nenhuma
conta seja duplicada.
Métodos sugeridos:
void adicionarConta(Set<Integer> contas, int numeroConta) – adiciona uma conta ao
conjunto, caso ainda não exista.
boolean existeConta(Set<Integer> contas, int numeroConta) – verifica se a conta já está cadastrada.
void exibirContas(Set<Integer> contas) – exibe todas as contas cadastradas.
*/

package br.com.ArrayLists.exercicios.exerc01;

import java.util.HashSet;
import java.util.Set;

public class ContasUnicas {
    //Adicionar Contas
    public static void adicionarConta(Set<Integer> contas, int numeroConta) {
        if (contas.add(numeroConta)) {
            System.out.println("Conta " + numeroConta + " adicionada com sucesso!");
        } else {
            System.out.println("Conta " + numeroConta + " já cadastrada!");
        }
    }

    //Verifica se conta ja existe
    public static boolean existeConta(Set<Integer> contas, int numeroConta) {
        return contas.contains(numeroConta);
    }

    //Exibir contas
    public static void exibirContas(Set<Integer> contas) {
        if (contas.isEmpty()) {
            System.out.println("Nenhuma conta cadastrada!");
        } else {
            System.out.println("Contas Cadastrada: ");
            for (Integer conta : contas) {
                System.out.println("- " + conta);
            }
        }
    }

    public static void main(String[] args) {
        Set<Integer> contas = new HashSet<>();

        //Adicionar contas
        adicionarConta(contas, 123);
        adicionarConta(contas, 456);
        adicionarConta(contas, 123); //Duplicada

        //Verificar se conta existe
        System.out.println("Conta 123 existe?: " + (existeConta(contas, 123) ? "Existe" : "Não existe"));
        System.out.println("Conta 730 existe?: " + (existeConta(contas, 730) ? "Existe" : "Não existe"));

        exibirContas(contas);
    }
}
