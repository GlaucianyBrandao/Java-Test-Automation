package org.example.whiles;

import java.util.Scanner;

public class Exemplo05 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int contador = 0;
        double nota = 0;
        while(contador < 5){
            System.out.println("Digite a nota: ");
             nota = scan.nextDouble();

            contador++;
        }
        System.out.println("Nota: " + nota);
    }
}
