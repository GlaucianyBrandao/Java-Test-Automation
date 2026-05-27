package org.example.exemplo01;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

@DisplayName("Testes parametrizados da Calculadora de Descontos!")
public class CalculadoraDescontoTest {

    @ParameterizedTest
    @CsvSource({
            "50, 0",
            "100, 5",
            "200, 10",
            "500, 50",
            "800, 80",
            "1000, 150",
            "2000, 300"
    })
    @DisplayName("Deve calcular a grade de descontos corretamente")
    void deveCalcularDescontoCorretamente(double valor, double descontoEsperado){
        CalculadoraDesconto calculadora =  new CalculadoraDesconto();

        double desconto = calculadora.calcular(valor);

        assertEquals(descontoEsperado, desconto);
    }
    @ParameterizedTest
    @CsvSource({
            "50, BRONZE",
            "100, PRATA",
            "200, PRATA",
            "500, OURO",
            "800, OURO",
            "1000, PREMIUM",
            "2000, PREMIUM"
    })
    @DisplayName("Deve classificar corretamente os clientes")
    void deveClassificarClientesCorretamente(double valor,String classificacaoEsperada){
        CalculadoraDesconto calculadora = new CalculadoraDesconto();

        String classificacao = calculadora.classificarCliente(valor);

        assertEquals(classificacaoEsperada, classificacao);
    }
    @ParameterizedTest
    @ValueSource(doubles = {-1,-10,-100})
    @DisplayName("Nao deve aceitar valor negativo")
    void naoDeveAceitarValorNegativo(double valor){
        CalculadoraDesconto calculadora =  new CalculadoraDesconto();

        assertThrows(IllegalArgumentException.class, () -> calculadora.calcular(valor));
    }




}
