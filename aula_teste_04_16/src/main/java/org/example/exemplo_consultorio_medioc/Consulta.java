package org.example.exemplo_consultorio_medioc;

public class Consulta {
    private String data;
    private String observacoes;
    private String hora;

    private Medico medico;
    private Paciente paciente;

    public Consulta(String data, String observacoes, String hora, Medico medico, Paciente paciente) {
        this.data = data;
        this.observacoes = observacoes;
        this.hora = hora;
        this.medico = medico;
        this.paciente = paciente;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public Medico getMedico() {
        return medico;
    }

    public void setMedico(Medico medico) {
        this.medico = medico;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }
}
