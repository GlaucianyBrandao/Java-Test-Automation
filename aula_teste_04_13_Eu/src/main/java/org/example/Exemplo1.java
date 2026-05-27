package org.example;
import java.util.Scanner;

public class Exemplo1 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Digite seu nome: ");
        String nome = scan.next();

        System.out.println("Bem vindo, " + nome);

//Pergunto pro usuario o ano que nasceu
//Calcule sua idade.
//Mostre a idade pro usuario



        System.out.println("Qual o ano que voce nasceu?");
        int ano_nascimento = scan.nextInt();

        int idade = 2026 - ano_nascimento;

        System.out.println("Sua idade é: "+idade);

        if(idade <=18){
            System.out.println("Maior de idade");
        }else{
            System.out.println("Menor de idade");
        }

    }
}