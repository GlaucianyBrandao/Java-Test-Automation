package org.glau;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.* ;

class ContaBancariaTest {
    @Test
    void naoPermiteSaqueMaiorQueSaldo(){
        ContaBancaria contaBancaria = new ContaBancaria(500);

        assertThrows(IllegalArgumentException.class, () -> contaBancaria.sacar(501));
        assertEquals(500, contaBancaria.getSaldo());
        }


    @Test
    void naoPermiteSaqueNegativo(){
        ContaBancaria contaBancaria = new ContaBancaria(99);
        assertThrows(IllegalArgumentException.class, () -> contaBancaria.sacar(-1));
        assertEquals(99, contaBancaria.getSaldo());
    }
}


