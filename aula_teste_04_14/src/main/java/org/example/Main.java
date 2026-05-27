package org.example;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Nota 1: ");
        double nota1 = scan.nextDouble();

        System.out.println("Nota 2: ");
        double nota2 = scan.nextDouble();

        System.out.println("Nota 3: ");
        double nota3 = scan.nextDouble();

        System.out.println("Nota 4: ");
        double nota4 = scan.nextDouble();

        System.out.println("Nota 5: ");
        double nota5 = scan.nextDouble();

        double media = (nota1+nota2+nota3+nota4+nota5)/5;
        System.out.println("Media: " + media);

        if(media >=7){
            System.out.println("Aprovado");
        }else{
            System.out.println("Reprovado");
        }


    }
}