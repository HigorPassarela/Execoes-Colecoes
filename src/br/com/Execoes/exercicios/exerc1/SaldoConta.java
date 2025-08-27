package br.com.Execoes.exercicios.exerc1;

import java.util.Scanner;

public class SaldoConta {
    public static void main(String[] args) {
        // Vetor com saldos de 10 contas bancárias (valores fictícios)
        double saldo[] = {100, 300, 400, 120, 500, 230, 1000, 800, 900, 754};
        Scanner sc = new Scanner(System.in);

        int indice = sc.nextInt();
        try {
            // Tenta acessar a conta no índice digitado
            System.out.println("Saldo da conta " + indice + ": R$ " + saldo[indice]);
        } catch (ArrayIndexOutOfBoundsException e) {
            // Caso o índice seja inválido (menor que 0 ou maior que 9), entra aqui
            System.out.println("Conta não encontrada!" + e.getMessage());
        }
        sc.close();// Fecha o Scanner (boa prática para liberar recurso)
    }
}
