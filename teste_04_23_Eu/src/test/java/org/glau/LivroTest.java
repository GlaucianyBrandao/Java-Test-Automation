package org.glau;
import org.junit.jupiter.api.Test;
import java.awt.*;
import static org.junit.jupiter.api.Assertions.*;

public class LivroTest {
    //Um livro precisa ter um título válido
    @Test
    void deveTerTituloValido(){
        String titulo = "João e Maria";
        Livro livro = new Livro(titulo);
        assertEquals("João e Maria", livro.getTitulo());
        assertFalse(livro.isEmprestado());
    }
    @Test
    void deveExibirErroParaTituloNull() {
        assertThrows(IllegalArgumentException.class, () -> new Livro(null));
    }
    @Test
    void deveExibirErroParaTituloVazio() {
        assertThrows(IllegalArgumentException.class, () -> new Livro(""));
    }
    //Um livro pode ser emprestado
    @Test
    void deveEmprestarLivroSeNaoEstiverEmprestado() {
        Livro livro = new Livro("João e Maria");
        livro.emprestar();
        assertTrue(livro.isEmprestado());
    }
    //Um livro não pode ser emprestado duas vezes seguidas
    @Test
    void naoDevePermitirEmprestimoDuplicado(){
        Livro livro = new Livro("João e Maria");
        livro.emprestar();
        assertThrows(IllegalStateException.class, () -> livro.emprestar());
    }
    //Um livro só pode ser devolvido se estiver emprestado
    @Test
    void deveAceitarDevolucaoApenasSeEstiverEmprestado() {
        Livro livro = new Livro("João e Maria");
        assertThrows(IllegalStateException.class, () -> livro.devolver());
    }
    @Test
    void deveAceitarDevolucaoApenasSeLivroEstiverEmprestado(){
        Livro livro = new Livro("João e Maria");
        livro.emprestar();
        assertTrue(livro.isEmprestado());
        livro.devolver();
        assertFalse(livro.isEmprestado());
    }
    @Test
    void devePermitirEmprestarAposDevolver() {
        Livro livro = new Livro("João e Maria");
        livro.emprestar();
        assertTrue(livro.isEmprestado());
        livro.devolver();
        assertFalse(livro.isEmprestado());
        livro.emprestar();
        assertTrue(livro.isEmprestado());
    }

}
