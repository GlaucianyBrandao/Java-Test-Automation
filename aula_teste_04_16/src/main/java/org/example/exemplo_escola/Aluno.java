package org.example.exemplo_escola;

public class Aluno extends Pessoa{

    private double media;


    public Aluno(int id, String nome, String cpf, String dataNascimento, double media) {
        super(id, nome, cpf, dataNascimento);
        this.media = media;
    }

    public double getMedia() {
        return media;
    }

    public void setMedia(double media) {
        this.media = media;
    }
}

