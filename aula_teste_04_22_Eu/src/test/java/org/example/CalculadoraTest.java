package org.example;

import static org.junit.jupiter.api.Assertions.* ;
import org.junit.jupiter.api.Test;

public class CalculadoraTest {

    @Test
    void deveSomarDoisNumerosCorretamente(){
        //AAA
        //Arrange, act, assert

        //Arrange
        Calculadora calculadora = new Calculadora();

        //Act
        int resultado = calculadora.somar(2,3);

        //Assert
        assertEquals(5, resultado);
    }
    @Test
    void deveLancarErroQuandoDividirPorZero(){
        Calculadora calculadora = new Calculadora();

        assertThrows(IllegalArgumentException.class, () -> calculadora.dividir(10,0));
    }
}
