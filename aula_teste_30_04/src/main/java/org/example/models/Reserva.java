package org.example.models;

import org.example.enums.StatusReserva;
import org.example.exceptions.ReservaException;

import java.time.LocalDate;
import java.util.UUID;

public class Reserva {
    private String id;
    private Quarto quarto;
    private String nomeHospede;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private StatusReserva status;

    public Reserva(Quarto quarto, String nomeHospede, LocalDate dataInicio, LocalDate dataFim) {
        if(quarto == null){
            throw new IllegalArgumentException("O quarto é obrigatório.");
        }
        if(nomeHospede == null || nomeHospede.isBlank()){
            throw new IllegalArgumentException("O nome do hospede é obrigatório.");
        }
        if(dataFim.isBefore(dataInicio)){
            throw new IllegalArgumentException("A data de inicio é obrigatória.");

        }
        if(dataInicio == null ){
            throw new IllegalArgumentException("A data de inicio é obrigatória.");
        }

        if(dataFim == null ){
            throw new IllegalArgumentException("A data de fim é obrigatória.");
        }

        this.id = UUID.randomUUID().toString();
        status = StatusReserva.ATIVA;
        this.quarto = quarto;
        this.nomeHospede = nomeHospede;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
    }

    public String getId() {
        return id;
    }

    public Quarto getQuarto() {
        return quarto;
    }

    public String getNomeHospede() {
        return nomeHospede;
    }


    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public LocalDate getDataFim() {
        return dataFim;
    }

    public StatusReserva getStatus() {
        return status;
    }

    public void setStatus(StatusReserva status) {
        this.status = status;
    }

    public boolean estaAtiva(){
        return status == StatusReserva.ATIVA;
    }
    public boolean ehDoMesmoQuarto(Quarto quarto){
        return this.quarto.equals(quarto);
    }

    public boolean conflitaCom(Reserva outraReserva){
        return this.dataInicio.isBefore(outraReserva.dataFim)
                && this.dataFim.isAfter(outraReserva.dataInicio);
    }
    public void cancelar(){
        if(status == StatusReserva.CANCELADA){
            throw new ReservaException("Reserja ja esta cancelada");
        }
        this.status =  StatusReserva.CANCELADA;
    }


}


