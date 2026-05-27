package org.example.exemplo_consultorio_medioc;

public class Medico {
    private String nome;
    private String especializacao;

    public Medico(String nome, String especializacao) {
        this.nome = nome;
        this.especializacao = especializacao;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEspecializacao() {
        return especializacao;
    }

    public void setEspecializacao(String especializacao) {
        this.especializacao = especializacao;
    }
}
