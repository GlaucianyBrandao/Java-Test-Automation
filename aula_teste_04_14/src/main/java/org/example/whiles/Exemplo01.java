package org.example.whiles;

import java.util.Scanner;

public class Exemplo01 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int contador = 0;

        while(contador < 5){
            System.out.println(contador);

            contador++;
        }

        int opcao = 1;
        while(opcao == 1){
            System.out.println("Bem vindo ao sistema, 1-Repetir 2-Sair");
            opcao = scan.nextInt();
        }


    }
}
