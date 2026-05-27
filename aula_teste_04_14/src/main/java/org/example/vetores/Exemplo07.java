package org.example.vetores;

import java.util.Scanner;

public class Exemplo07 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Quantas disciplinas tem na sua escola? ");
        int quantidade = scan.nextInt();

        String[] disciplinas = new String[quantidade];

        System.out.println();

        for (int i = 0; i < disciplinas.length;i++){
            System.out.println("\nDigite a disciplina: ");
            System.out.print(" > ");
            disciplinas[i] = scan.next();
        }

        System.out.println("\nDisciplinas cadastradas: ");

        for (int i = 0; i < disciplinas.length; i++) {
            System.out.println("-- " + disciplinas[i]);
        }

    }
}
