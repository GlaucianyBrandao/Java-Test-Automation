package org.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class UsuarioTest {

    @Test
    void deveValidarMaiorIdade(){
        Usuario u =  new Usuario();
        u.idade = 19;
        u.nome = "Motorista";

        assertTrue(u.verificarSePodeDirigir());
    }

    @Test
    void deveRetornarFalsoQuandoIdadeMenorQue18(){
        Usuario u =  new Usuario();
        u.idade = 15;
        u.nome = "Motorista";
        assertFalse(u.verificarSePodeDirigir());
    }
}
