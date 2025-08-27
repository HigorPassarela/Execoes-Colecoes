package br.com.Execoes.exemplo;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ExemploIOException {
    public static void main(String[] args) {
        /*try{
            BufferedReader br = new BufferedReader(new FileReader("arquivo.txt"));
            System.out.println(br.readLine());
            br.close();
        } catch (IOException e) {
            System.out.println("Erro ao acessar arquivo: " + e.getMessage());
        }*/

        try (BufferedReader br = new BufferedReader(new FileReader("C:\\\\Users\\\\dev05\\\\IdeaProjects\\\\Execoes\\\\src\\\\br\\\\com\\\\execoes\\\\exemplo\\\\arquivo.txt")))//Caminho para o arquivo
        {
            String linha;
            while ((linha = br.readLine()) != null) {
                System.out.println(linha);
            }
        } catch (IOException e) {
            System.out.println("Erro ao acessar arquivo: " + e.getMessage());
        }

    }
}
