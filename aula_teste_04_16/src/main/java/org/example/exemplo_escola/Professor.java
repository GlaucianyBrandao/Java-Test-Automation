package org.example.exemplo_escola;

public class Professor  extends Pessoa {

    private int cargaHoraria;
    private double salario;
    private String disciplina;

    public Professor(
            int id,
            String nome,
            String cpf,
            String dataNascimento,
            int cargaHoraria,
            double salario,
            String disciplina
    ) {
        super(id, nome, cpf, dataNascimento);
        this.cargaHoraria = cargaHoraria;
        this.salario = salario;
        this.disciplina = disciplina;
    }

    public int getCargaHoraria() {
        return cargaHoraria;
    }

    public void setCargaHoraria(int cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public String getDisciplina() {
        return disciplina;
    }

    public void setDisciplina(String disciplina) {
        this.disciplina = disciplina;
    }
}
