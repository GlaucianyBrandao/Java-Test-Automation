package org.example.vetores;

import java.util.Arrays;
import java.util.Scanner;

public class Exemplo08 {
    public static void main(String[] args) {
        Scanner scan =  new Scanner(System.in);

        System.out.println("Quantas notas voce quer cadastrar? ");
        int qtd = scan.nextInt();

        double[] notas = new double[qtd];
        double soma= 0;

        for (int i = 0; i < notas.length; i++) {
            System.out.println("Digite a nota: ");
            notas[i] = scan.nextDouble();

            soma += notas[i];
        }

        double media = soma / notas.length;

        System.out.println("Media: "+media);
    }
}
