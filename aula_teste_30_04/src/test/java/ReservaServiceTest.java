import org.example.enums.StatusReserva;
import org.example.exceptions.ReservaException;
import org.example.models.Quarto;
import org.example.models.Reserva;
import org.example.services.ReservaServiceCorrigido;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.nio.channels.AsynchronousServerSocketChannel;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ReservaServiceTest {

    private ReservaServiceCorrigido reservaService;
    private Quarto quarto01;
    private Quarto quarto02;

    @BeforeEach
    void setup(){
        reservaService =  new ReservaServiceCorrigido();

        quarto01 =  new Quarto(
                101,
                "Quarto extremamente luxuoso com vista para o mar",
                "Luxo"
        );
        quarto02 =  new Quarto(
                102,
                "Quarto simples",
                "Standard"
        );
    }

    @Test
    @DisplayName("Deve criar uma reserva valida com status ATIVA")
    void deveCriarReservaLida(){
        Reserva reserva = reservaService.criarReserva(
                quarto01,
                "Javana Silva",
                LocalDate.of(1990, 02, 15),
                LocalDate.of(1990, 02, 20)

        );

        assertNotNull(reserva.getId());
        assertEquals("Javana Silva", reserva.getNomeHospede());
        assertEquals(LocalDate.of(1990, 02, 15), reserva.getDataInicio());
        assertEquals(LocalDate.of(1990, 02, 20), reserva.getDataFim());
        assertEquals(StatusReserva.ATIVA, reserva.getStatus());
        assertTrue(reserva.estaAtiva());

    }

    @Test
    @DisplayName("Deve adicionar a reserva na lista de reservas")
    void deveAdicionarReservaNaLista(){
        Reserva reserva = reservaService.criarReserva(
                quarto01,
                "Javana Silva",
                LocalDate.of(1990, 02, 15),
                LocalDate.of(1990, 02, 20)
        );
        ArrayList<Reserva> reservas = reservaService.listarReservas();

        assertEquals(1, reservas.size());
        assertTrue(reservas.contains(reserva));
    }

    @Test
    @DisplayName("Nao deve criar reserva com data de saida anterior à data de entrada")
    void naoDeveCriarREservaComDataSaidaAnteriorEntrada(){
        IllegalArgumentException exception  = assertThrows(
                IllegalArgumentException.class,
                () -> reservaService.criarReserva(
                        quarto01,
                        "Javana Silva",
                        LocalDate.of(1990, 02, 15),
                        LocalDate.of(1990, 01, 20)
                )
        );
    }



    @Nested
    class DatasInvalidas{


        @Test
        @DisplayName("Nao deve permitir reserva conflitando no mesmo quarto")
        void naoDevePermitirReservaConflitanteNoMesmoQuarto(){
            reservaService.criarReserva(
                    quarto01,
                    "Javana Silva",
                    LocalDate.of(1990, 02, 15),
                    LocalDate.of(1990, 02, 20)
            );

            ReservaException exception =  assertThrows(
                    ReservaException.class,
                    () ->  reservaService.criarReserva(
                            quarto01,
                            "Javilson Souza",
                            LocalDate.of(1990, 02, 15),
                            LocalDate.of(1990, 02, 20)
                    )
            );
            assertEquals("Quarto indisponivel", exception.getMessage());
        }

        @Test
        @DisplayName("Nao deve permitir resevar que enovlver completamente outra reserva")
        void naoDevePermitirReservaQueEnvolveOutraReserva(){
            reservaService.criarReserva(
                    quarto01,
                    "Javana Silva",
                    LocalDate.of(1990, 02, 15),
                    LocalDate.of(1990, 02, 20)
            );

            ReservaException exception =  assertThrows(
                    ReservaException.class,
                    () ->  reservaService.criarReserva(
                            quarto01,
                            "Javilson Souza",
                            LocalDate.of(1990, 02, 14),
                            LocalDate.of(1990, 02, 21)
                    )
            );
            assertEquals("Quarto indisponivel", exception.getMessage());
        }
    }

    @Test
    @DisplayName("Nao deve permitir reserva conflitando no mesmo quarto")
    void naoDevePermitirReservaConflitanteNoMesmoQuarto(){
        reservaService.criarReserva(
                quarto01,
                "Javana Silva",
                LocalDate.of(1990, 02, 15),
                LocalDate.of(1990, 02, 20)
        );

        ReservaException exception =  assertThrows(
                ReservaException.class,
                () ->  reservaService.criarReserva(
                        quarto01,
                        "Javilson Souza",
                        LocalDate.of(1990, 02, 15),
                        LocalDate.of(1990, 02, 20)
                )
        );
        assertEquals("Quarto indisponivel", exception.getMessage());
    }










}
