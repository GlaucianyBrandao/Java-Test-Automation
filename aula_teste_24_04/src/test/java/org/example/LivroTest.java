package org.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class LivroTest {
    //Um lIvro precisa ter um titulo valido
    //Um livro pode ser emprestado
    //Um livro nao pode ser emprestado duas vezes seguidas
    //Um livro so pode ser devolvido se estiver emprestado

    @Test
    void deveCriarLivroComTituloValido(){
        Livro livro =  new Livro("Senhor dos Javas");
        assertEquals("Senhor dos Javas", livro.getTitulo());
        assertFalse(livro.isEmprestado());
    }

    @Test
    void naoDeveCriarLivroComTituloVazio(){
        assertThrows(IllegalArgumentException.class, () -> new Livro(""));
    }

    @Test
    void naoDeveCriarLivroComTituloNull(){
        assertThrows(IllegalArgumentException.class, () -> new Livro(null));
    }

    @Test
    void deveEmprestarLivroDisponivel(){
        Livro livro =  new Livro("O sennhor dos javas");

        livro.emprestar();

        assertTrue(livro.isEmprestado());
    }

    @Test
    void naoDeveEmprestarLivroJaEmprestado(){
        Livro livro =  new Livro("Boolean Potter");

        livro.emprestar();

        assertThrows(IllegalStateException.class, () -> livro.emprestar());
    }
    @Test
    void deveDevolverLivroEmprestado(){
        Livro livro =  new Livro("Romeu e Pythonieta");

        livro.emprestar();
        livro.devolver();
        assertFalse(livro.isEmprestado());
    }

    @Test
    void naoDeveDevolverLivroNaoEmprestado(){
        Livro livro =  new Livro("Percy Junitson e o ladrao de Testes");

        assertThrows(IllegalStateException.class, () -> livro.devolver());

        assertFalse(livro.isEmprestado());
    }






}
