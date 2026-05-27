package org.glau;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.Month;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class QuartoTest {

    private Cliente cliente1;
    private  Cliente cliente2;
    private Quarto quarto1;
    private Quarto quarto2;

    @BeforeEach
    void setUp() {
        cliente1 = new Cliente("Roberto");
        cliente2 = new Cliente("Ana");
        quarto1 = new Quarto(1);
        quarto2 = new Quarto(2);
    }
    @Test
    void deveRejeitarReservaComDatasConflietantesParaOMesmoQuarto() {

        LocalDate dataEntrada1 = LocalDate.of(2026, Month.AUGUST,5);
        LocalDate dataSaida1 = LocalDate.of(2026, Month.AUGUST,31);

        Reserva reserva1 = new Reserva(cliente1, quarto1,dataEntrada1,dataSaida1);

        LocalDate dataEntrada2 = LocalDate.of(2026, Month.AUGUST,3);
        LocalDate dataSaida2 = LocalDate.of(2026, Month.AUGUST,30);

        Reserva reserva2 = new Reserva(cliente2, quarto1,dataEntrada2,dataSaida2);

        quarto1.reservarQuarto(reserva1);

        assertThrows(IllegalArgumentException.class, () -> quarto1.reservarQuarto(reserva2));
    }
    @Test
    void devePermitirReservasParaMesmaDataEmQuartosDiferentes() {

        LocalDate dataEntrada1 = LocalDate.of(2026, Month.AUGUST,5);
        LocalDate dataSaida1 = LocalDate.of(2026, Month.AUGUST,31);

        Reserva reserva1 = new Reserva(cliente1, quarto1,dataEntrada1,dataSaida1);


        LocalDate dataEntrada2 = LocalDate.of(2026, Month.AUGUST,5);
        LocalDate dataSaida2 = LocalDate.of(2026, Month.SEPTEMBER,30);

        Reserva reserva2 = new Reserva(cliente2, quarto2,dataEntrada2,dataSaida2);

        quarto1.reservarQuarto(reserva1);

        assertDoesNotThrow(() -> quarto2.reservarQuarto(reserva2));

    }
    @Test
    void deveCancelarReserva() {

        LocalDate dataEntrada = LocalDate.of(2026, Month.AUGUST,5);
        LocalDate dataSaida = LocalDate.of(2026, Month.AUGUST,31);

        Reserva reserva = new Reserva(cliente1, quarto2,dataEntrada,dataSaida);

        reserva.cancelar();

        assertEquals(StatusReserva.CANCELADA, reserva.getStatus());

    }
    @Test
    void naoDeveBloquearReservasAposCancelamento() {

        LocalDate dataEntrada1 = LocalDate.of(2026, Month.AUGUST,5);
        LocalDate dataSaida1 = LocalDate.of(2026, Month.AUGUST,31);

        Reserva reservaInicial = new Reserva(cliente1, quarto1,dataEntrada1,dataSaida1);

        quarto1.reservarQuarto(reservaInicial);

        reservaInicial.cancelar();

        LocalDate dataEntrada2 = LocalDate.of(2026, Month.AUGUST,5);
        LocalDate dataSaida2 = LocalDate.of(2026, Month.AUGUST,31);

        Reserva novaReserva = new Reserva(cliente2, quarto1,dataEntrada2,dataSaida2);

        assertDoesNotThrow(() -> quarto1.reservarQuarto(novaReserva));

    }
}
