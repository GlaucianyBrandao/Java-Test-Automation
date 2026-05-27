package org.example.exemplo_escola;

public class Diretor extends Pessoa {

    private double salario;
    private String agenda;

    public Diretor(int id, String nome, String cpf, String dataNascimento, double salrio, String agenda) {
        super(id, nome, cpf, dataNascimento);
        this.salario = salrio;
        this.agenda= agenda;
    }


    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public String getAgenda() {
        return agenda;
    }

    public void setAgenda(String agenda) {
        this.agenda = agenda;
    }
}
