package org.glau;

public class Produto {
    private Long id;
    private String nome;
    private double preco;
    private int estoque;
    public Produto(Long id, String nome, double preco, int estoque) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
    }
    public void reduzirEstoque(int quantidade) {
        if (quantidade <= 0) throw new IllegalArgumentException();
        if (quantidade > estoque) throw new IllegalArgumentException();
        estoque -= quantidade;
    }
}