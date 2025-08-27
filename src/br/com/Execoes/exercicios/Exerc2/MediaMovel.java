package br.com.Execoes.exercicios.Exerc2;

import java.util.Locale;
import java.util.Scanner;

public class MediaMovel {
    public static void main(String[] args) {
        double valores[] = {100, 300, 400, 120, 500, 230, 1000, 800, 900, 754};
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);

        try{
            int indice = sc.nextInt();

            // Verifica se é possível calcular a média móvel
            if (indice < 2){
                throw new IllegalArgumentException("É necessário ter pelo menos 3 valores");
            }

            // Calcula a média móvel (atual + anterior + anterior ao anterior) / 3
            double mm = (valores[indice] + valores[indice - 1] + valores[indice - 2]) / 3.0;

            System.out.println("Média móvel (dia " + (indice + 1) + "): " + mm);
        } catch (IllegalArgumentException e){
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e){
            System.out.println("Error: Entrada Invalida!");
        } finally {
            sc.close();
        }
    }
}
