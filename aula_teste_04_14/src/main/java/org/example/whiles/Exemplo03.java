package org.example.whiles;

import java.util.Scanner;

public class Exemplo03 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        while(true){
            System.out.println("1)Mostrar Mensagem");
            System.out.println("2)Sair");
            System.out.print("Escolha: ");
            int menu= scan.nextInt();

            if(menu == 1){
                System.out.println("\nOI, eu sou a mensagem!\n");
            }else{
                break;
            }
        }

        System.out.println("SAIU DO WHILE");
    }
}
