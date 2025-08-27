package br.com.ArrayLists.exemploarraylist;

import java.util.ArrayList;

public class ExemploArrayList {
    public static void main(String[] args) {
        //Criando ArrayList
        ArrayList<String> nomes = new ArrayList<>();

        //Adicionando elementos no final
        nomes.add("Ana");
        nomes.add("Carlos");
        nomes.add("Bruna");
        System.out.println("Lista inicial: " + nomes);

        //Acessando elementos
        System.out.println("Primeiro: " + nomes.get(0));
        System.out.println("Ultimo: " + nomes.get(nomes.size() - 1));
        System.out.println("Elemento : " + nomes.get(2));

        //
    }
}
