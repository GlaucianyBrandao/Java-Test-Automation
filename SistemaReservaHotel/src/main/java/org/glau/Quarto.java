package org.glau;

import java.util.ArrayList;
import java.util.List;

public class Quarto {
    private int numero;
    private final List<Reserva> reservas = new ArrayList<>();

    public Quarto(int numero) {
        this.numero = numero;
    }
    public int getNumero() {
        return numero;
    }
    public void  reservarQuarto(Reserva novaReserva) {
        if (novaReserva == null) {
            throw new IllegalArgumentException("Reserva nula");
        }
        if (novaReserva.getQuarto()!= this) {
            throw new IllegalArgumentException("Reserva com quarto incorreto");
        }
        for (Reserva existente : reservas) {
            if (existente.getStatus() ==StatusReserva.CANCELADA) {
                continue;
            }
            if (datasConflitantes(existente, novaReserva)) {
                throw new IllegalArgumentException("O quarto já está reservado para o periodo selecionado");
            }

        }
        reservas.add(novaReserva);
    }
    private boolean datasConflitantes(Reserva a, Reserva b) {
        return a.getDataEntrada().isBefore(b.getDataSaida())
                && b.getDataEntrada().isBefore(a.getDataSaida());
    }

}
