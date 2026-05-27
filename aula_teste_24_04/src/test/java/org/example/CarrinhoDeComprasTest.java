package org.example;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;

public class CarrinhoDeComprasTest {

    private CarrinhoDeCompras carrinho;
    private Produto produto1;
    private Produto produto2;

    @BeforeEach
    void setup(){
        carrinho = new CarrinhoDeCompras();
        produto1 = new Produto("Javacapone", "Oracle", 20);
        produto2 = new Produto("Jabooleani","Alunos", 30);
    }
//    @AfterEach
//    void tearDown(){
//        System.out.println("Teste finalizado");
//        carrinho.limpar();
//    }
//
//    @Test
//    @DisplayName("Deve adicionar produtos ao carrinho")
//    void deveAdicionarProdutos(){
//        assertEquals(2, carrinho.getQuantidadeProdutos());
//        assertTrue(carrinho.contemProduto(produto1));
//        assertTrue(carrinho.contemProduto(produto2));
//    }
//
//    @Test
//    @DisplayName("Nao deve adicionar produto null ao carrinho")
//    void naoDeveAdicionarProdutoNull(){
//        assertThrows(IllegalArgumentException.class, () -> carrinho.adicionarProduto(null));
//    }
//    @Test
//    @DisplayName("Deve remover produto existente do carrinho")
//    void deveRemoverProduto(){
//        carrinho.adicionarProduto(produto1);
//        carrinho.removerProduto(produto1);
//
//        assertEquals(0, carrinho.getQuantidadeProdutos());
//        assertFalse(carrinho.contemProduto(produto1));
//    }
//
//    @Test
//    @DisplayName("Deve calcular preco total dos produtos no carrinho corretamente")
//    void deveCalcularTotal(){
//        carrinho.adicionarProduto(produto1);
//        carrinho.adicionarProduto(produto2);
//
//        double total =  carrinho.calcularTotal();
//
//        assertEquals(50, total);
//    }

    @RepeatedTest(10)
    void testeRepetido(){
        carrinho.adicionarProduto(produto1);

        assertEquals(1, carrinho.getQuantidadeProdutos());
    }

    //------------------------
    //CONTEXTO: Carrinho Vazio
    //-------------------------
    @Nested
    @DisplayName("Quando o carrinho esta vazio")
    class CarrinhoVazio{
        @Test
        @DisplayName("Deve ter a quantidade 0")
        void deveTerQuantidadeZero(){
            assertEquals(0, carrinho.getQuantidadeProdutos());
        }
        @Test
        @DisplayName("Nao deve conter nehum produto")
        void naoDeveConterProduto(){
            assertFalse(carrinho.contemProduto(produto1));
            assertFalse(carrinho.contemProduto(produto2));
        }

        @Test
        @DisplayName("O preco total dos produtos deve ser 0")
        void totalDeveSerZero(){
            assertEquals(0, carrinho.calcularTotal());
        }

        @Test
        @DisplayName("Nao deve permitir remover produto")
        void naoDevePermitirRemoverProduto(){
            assertThrows(IllegalArgumentException.class, () -> carrinho.removerProduto(produto1));
            assertThrows(IllegalArgumentException.class, () -> carrinho.removerProduto(produto2));
        }
    }

    @Nested
    @DisplayName("Quando o carrinho possui produto")
    class CarrinhoComProdutos{
        @BeforeEach
        void AdicionarPRodutos(){
            carrinho.adicionarProduto(produto1);
            carrinho.adicionarProduto(produto2);
        }

        @AfterEach
        void tearDown(){
            System.out.println("Teste finalizado");
            carrinho.limpar();
        }

        @Test
        @DisplayName("Deve ter quantidade correta")
        void deveTerQuantidadeCorreta(){
            assertEquals(2, carrinho.getQuantidadeProdutos());
        }
        @Test
        @DisplayName("Deve conter os produtos adicionados")
        void deveConterProdutos(){
            assertTrue(carrinho.contemProduto(produto1));
            assertTrue(carrinho.contemProduto(produto2));
        }
        @Test
        @DisplayName("Deve calcular a soma total dos produtos corretamente")
        void deveCalcularTotal(){
            assertEquals(50, carrinho.calcularTotal());
        }

    }

}
