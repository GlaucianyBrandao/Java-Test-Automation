package org.example;

public class Usuario {
    public int idade;
    public String nome;

    public boolean verificarSePodeDirigir(){
        return idade >= 18;
    }
}
