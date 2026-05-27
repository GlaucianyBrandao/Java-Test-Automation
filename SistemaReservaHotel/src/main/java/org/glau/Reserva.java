package org.glau;

import java.time.LocalDate;

public class Reserva {

        private Cliente cliente;
        private Quarto quarto;
        private LocalDate dataEntrada;
        private LocalDate dataSaida;
        private StatusReserva status;

    public Reserva(Cliente cliente, Quarto quarto, LocalDate dataEntrada, LocalDate dataSaida) {

        if (!dataSaida.isAfter( dataEntrada)) {
            throw new IllegalArgumentException(
                    "A data de saida deve ser depois que a data de entrada."
            );
        }
        if(dataEntrada.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "A data de entrada não pode ser antes da data de hoje"
            );
        }

        this.cliente = cliente;
        this.quarto = quarto;
        this.dataEntrada = dataEntrada;
        this.dataSaida = dataSaida;
        this.status = StatusReserva.ATIVA;

    }
    public Cliente getCliente() {
        return cliente;
    }
    public Quarto getQuarto() {
        return quarto;
    }
    public StatusReserva getStatus() {
       return status;
    }
    public LocalDate getDataEntrada(){
        return dataEntrada;
    }
    public LocalDate getDataSaida() {
        return dataSaida;
    }
    public void cancelar() {
        this.status = StatusReserva.CANCELADA;
    }
}
