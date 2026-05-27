package org.example.whiles;

import java.util.Scanner;

public class Exemplo04 {
    public static void main(String[] args) {
        Scanner scan =  new Scanner(System.in);

        while (true){
            System.out.println("\n1) Cadastrar notas");
            System.out.println("2) Sair");
            System.out.print("> ");
            int menu = scan.nextInt();

            if(menu == 1){
                System.out.println("\nBem vindo ao cadastro de notas!\n");
                System.out.println("Nota 1: ");
                System.out.print("> ");
                double nota1 = scan.nextDouble();

                System.out.println("Nota 2: ");
                System.out.print("> ");
                double nota2= scan.nextDouble();

                double media  = (nota1+ nota2)/2;
                System.out.println("Media: " + media);
                if(media >= 7){
                    System.out.println("Aprovado");
                }else {
                    System.out.println("Reprovado");
                }
            }else if(menu ==2){
                System.out.println("\nENCERRANDO O SISTEMA...");
                break;
            }else{
                System.out.println("\nEntrada incorreta");
            }

        }
    }
}
