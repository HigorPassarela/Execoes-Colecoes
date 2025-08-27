/*
AUTOR: Higor do Nascimento Passarela
Data: 27/08/2025
Progama que:
Armazene os saldos dos clientes em um Map<String, Double>, onde a chave é o número da conta e o
valor é o saldo.
Métodos sugeridos:
void adicionarCliente(Map<String, Double> contas, String numeroConta, double saldoInicial) –
cadastra um cliente.
void depositar(Map<String, Double> contas, String numeroConta, double valor) –
atualiza o saldo após um depósito.
void exibirSaldos(Map<String, Double> contas) – exibe todos os clientes com seus saldos.
*/

package br.com.ArrayLists.exercicios.exerc03;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

public class SaldoCliente {
    //Adicionar cliente
    public static void adicionarCliente(Map<String, Double> contas, String numeroConta, double saldoInicial) {
        if (contas.containsKey(numeroConta)) {
            System.out.println("Conta: " + numeroConta + " já cadastrada!");
        } else {
            contas.put(numeroConta, saldoInicial);
            System.out.println("Cliente da conta " + numeroConta + " adicionado com saldo inicial de R$ " + saldoInicial);
        }
    }

    //Depositar
    public static void depositar(Map<String, Double> contas, String numeroConta, double valor) {
        if (contas.containsKey(numeroConta)) {
            double saldoAtual = contas.get(numeroConta);
            contas.put(numeroConta, saldoAtual + valor);
            System.out.println("Depósito de R$ " + valor + " realizado na conta " + numeroConta +
                    ". Novo saldo: R$ " + contas.get(numeroConta));
        } else {
            System.out.println("Conta " + numeroConta + " não encontrado!");
        }
    }

    //Exibir dados
    public static void exibirSaldos(Map<String, Double> contas) {
        if (contas.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado!");
        } else {
            System.out.println("Saldo dos cliente: ");
            for (Map.Entry<String, Double> entrada : contas.entrySet()) {
                System.out.println("Conta: " + entrada.getKey() + " | Saldo: R$ " + entrada.getValue());
            }
        }
    }

    public static void main(String[] args) {
        Map<String, Double> contas = new HashMap<>();
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);
        int opcao;

        do {
            System.out.println("\n--- Menu Banco ---");
            System.out.println("1 - Adicionar Cliente");
            System.out.println("2 - Depositar");
            System.out.println("3 - Exibir Saldos");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o número da conta: ");
                    String conta = sc.nextLine();
                    System.out.print("Digite o saldo inicial: ");
                    double saldoInicial = sc.nextDouble();
                    adicionarCliente(contas, conta, saldoInicial);
                    break;

                case 2:
                    System.out.print("Digite o número da conta: ");
                    String contaDeposito = sc.nextLine();
                    System.out.print("Digite o valor do depósito: ");
                    double valor = sc.nextDouble();
                    depositar(contas, contaDeposito,valor);
                    break;

                case 3:
                    exibirSaldos(contas);
                    break;

                case 0:
                    System.out.println("Saindo do sistema...");
                    break;

                default:
                    System.out.println("Opção Inválida!");
            }
        } while (opcao != 0);
        sc.close();
    }
}
