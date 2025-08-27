package br.com.Execoes.exercicios.exerc3;

import java.util.Locale;
import java.util.Scanner;

public class PlanilhaRisco {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);

        //Matriz 5x5
        double matriz[][] = new double[5][5];
        
        try{
            for (int i = 0; i < 5; i++) {
                String[] entrada = sc.nextLine().split(" ");
                for (int j = 0; j < 5; j++) {
                    double valor = Double.parseDouble(entrada[j]);
                }
            }
        } catch (ArrayIndexOutOfBoundsException e){
            
        }

    }
}
