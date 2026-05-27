package org.example.services;

import org.example.exceptions.ReservaException;
import org.example.models.Quarto;
import org.example.models.Reserva;

import java.time.LocalDate;
import java.util.ArrayList;

public class ReservaServiceCorrigido {
    private ArrayList<Reserva> reservas =  new ArrayList<>();

    public Reserva criarReserva(
            Quarto quarto,
            String nomeHospede,
            LocalDate dataInicio,
            LocalDate dataFim
    ){
        Reserva novaReserva =  new Reserva(quarto,nomeHospede, dataInicio, dataFim);

        if(!estaDisponivel(novaReserva)){
            throw new ReservaException("Quarto indisponivel");
        }

        reservas.add(novaReserva);
        return novaReserva;
    }
    public ArrayList<Reserva> listarReservas(){
        return reservas;
    }

    public boolean estaDisponivel(Reserva novaReserva){
        return reservas.stream()
                .filter(reserva -> reserva.estaAtiva())
                .filter(reserva -> reserva.ehDoMesmoQuarto(novaReserva.getQuarto()))
                .noneMatch(reserva -> reserva.conflitaCom(novaReserva));
    }
    public void cancelar(String id){
        buscarPorId(id).cancelar();
    }
    public Reserva buscarPorId(String id){
        return reservas.stream()
                .filter(reserva -> reserva.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ReservaException("Resreva nao encontrada"));
    }





}
