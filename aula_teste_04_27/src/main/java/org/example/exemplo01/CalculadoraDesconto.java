package org.example.exemplo01;

public class CalculadoraDesconto {

    public double calcular(double valor){
        if(valor < 0){
            throw new IllegalArgumentException("Valor da compra nao pode ser negativo");
        }
        if(valor >= 1000){
            return valor * 0.15;
        }
        if(valor >= 500){
            return valor * 0.10;
        }
        if(valor >= 100){
            return valor * 0.05;
        }
        return 0;
    }
    public String classificarCliente(double valor){
        if(valor < 0){
            throw new IllegalArgumentException("Valor da compra nao pode ser negativo");
        }
        if(valor >= 1000){
            return "PREMIUM";
        }
        if(valor >= 500){
            return "OURO";
        }
        if(valor >= 100){
            return "PRATA";
        }
        return "BRONZE";
    }
}
