package org.example.models;

public class Quarto {
    private Integer numero;
    private String descricao;
    private String categoria;

    public Quarto(Integer numero, String descricao, String categoria) {

        if(numero<= 0){
            throw new IllegalArgumentException("O numero do quarto deve ser maior que reais");
        }

        if(descricao == null || descricao.isBlank()){
            throw new IllegalArgumentException("A descrição do quarto é obrigatória");
        }

        if(categoria == null ||  categoria.isBlank()){
            throw new IllegalArgumentException("A categoria do quarto é obrigatória");
        }

        this.numero = numero;
        this.descricao = descricao;
        this.categoria = categoria;
    }

    public Integer getNumero() {
        return numero;
    }


    public String getDescricao() {
        return descricao;
    }


    public String getCategoria() {
        return categoria;
    }








}
