package org.glau;

public class Livro {

    private String titulo;

    private boolean emprestado;

    public Livro(String titulo) {

        if (titulo == null || titulo.isEmpty()) {

            throw new IllegalArgumentException("Título não pode ser vazio");

        }

        this.titulo = titulo;

        this.emprestado = false;

    }

    public Livro() {

    }

    public String getTitulo() {

        return titulo;

    }

    public boolean isEmprestado() {

        return emprestado;

    }

    public void emprestar() {

        if (emprestado) {

            throw new IllegalStateException("Livro já está emprestado");

        }

        emprestado = true;

    }

    public void devolver() {

        if (!emprestado) {

            throw new IllegalStateException("Livro não está emprestado");

        }

        emprestado = false;

    }

}

