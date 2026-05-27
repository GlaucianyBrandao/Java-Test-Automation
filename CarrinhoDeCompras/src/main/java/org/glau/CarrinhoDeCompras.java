package org.glau;

import java.util.ArrayList;
import java.util.List;

public class CarrinhoDeCompras {
    private ArrayList<Produto> produtos =  new ArrayList<Produto>();
    private Produto[] vetor = new Produto[5];


    public CarrinhoDeCompras(){

    }

    public void adicionarProduto(Produto produto){
        if(produto == null){
            throw new IllegalArgumentException("Produto nao pde ser nulo");
        }
        produtos.add(produto);
    }
    public void removerProduto(Produto produto){
        if(produtos.contains(produto) == false){
            throw new IllegalArgumentException("Produto nao esta no carrinho");
        }
        produtos.remove(produto);
    }

    public int getQuantidadeProdutos(){
        return produtos.size();
    }

    public boolean contemProduto(Produto produto){
        return produtos.contains(produto);
    }

    public double calcularTotal(){
        double total = 0;

        for(Produto p : produtos){
            total += p.getPreco();
        }
        return total;
    }

    public void limpar(){
        produtos.clear();
    }

    private class Produto {
    }
}

