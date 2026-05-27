package org.glau;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.time.Month;
import static org.junit.jupiter.api.Assertions.*;

public class ReservaTest {
    private Cliente cliente;
    private Quarto quarto;

    @BeforeEach
    void setUp() {
        cliente = new Cliente("Roberto");
        quarto = new Quarto(1);
    }

    @Test
    void deveCriarReservaValida() {
        Reserva reserva = new Reserva(
                cliente,
                quarto,
                 LocalDate.of(2026, Month.APRIL, 30),
                 LocalDate.of(2026, Month.MAY, 5)
        );

        assertEquals(cliente, reserva.getCliente());
        assertEquals(quarto, reserva.getQuarto());

    }

    @Test
    void deveRejeitarDataSaidaAnteriorADataEntrada() {

        LocalDate dataEntrada = LocalDate.of(2026, Month.JUNE, 23);
        LocalDate dataSaida = LocalDate.of(2026, Month.MAY, 29);

        assertThrows(
                IllegalArgumentException.class, () -> new Reserva(cliente, quarto, dataEntrada, dataSaida)

        );
    }

    @Test
    void deveRejeitarDataEntradaNoPassado() {

        LocalDate dataEntrada = LocalDate.of(2026, Month.FEBRUARY, 23);
        LocalDate dataSaida = LocalDate.of(2026, Month.MAY, 29);

        assertThrows(
                IllegalArgumentException.class, () -> new Reserva(cliente, quarto, dataEntrada, dataSaida)
        );
    }

    @Test
    void deveRejeitarDataSaidaIgualDataEntrada() {

        LocalDate dataEntrada = LocalDate.of(2026, Month.JUNE, 23);
        LocalDate dataSaida = LocalDate.of(2026, Month.JUNE, 23);

        assertThrows(
                IllegalArgumentException.class, () -> new Reserva(cliente, quarto, dataEntrada, dataSaida)
        );

    }

}