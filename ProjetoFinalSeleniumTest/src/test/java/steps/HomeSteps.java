package steps;

import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.HomePage;
import pages.LoginPage;
import utils.TestData;

public class HomeSteps {

    private static WebDriver driver;
    private static WebDriverWait wait;
    private static LoginPage loginPage;
    private static String ultimoUsuarioDigitado;
    private static String ultimaSenhaDigitada;

    public static void setDriver(WebDriver webDriver) {
        driver = webDriver;
        loginPage = null;
    }

    public static void setWait(WebDriverWait webDriverWait) {
        wait = webDriverWait;
    }

    private LoginPage paginaLogin() {
        Assertions.assertNotNull(driver, "WebDriver nao foi inicializado. Verifique o Hooks @Before.");
        Assertions.assertNotNull(wait, "WebDriverWait nao foi inicializado. Verifique o Hooks @Before.");
        loginPage = new LoginPage(driver, wait);
        return loginPage;
    }

    private void acessarHomePage() {
        paginaLogin().acessar();
        ultimoUsuarioDigitado = TestData.USER_VALIDO;
        paginaLogin().preencherUsuario(ultimoUsuarioDigitado);
        ultimaSenhaDigitada = TestData.SENHA_VALIDA;
        paginaLogin().preencherSenha(ultimaSenhaDigitada);
        paginaLogin().clicarSignIn();
    }

    @Dado("que o usuário acessa a página inicial do site {string}")
    public void queOUsuarioAcessaAPaginaInicialDoSite(String nomeSite) {
        acessarHomePage();
    }

    @Quando("a página é carregada por completo")
    public void aPaginaECarregadaPorCompleto() {
        driver.getCurrentUrl();

    }

    @Entao("o sistema deve exibir os produtos {string} por {string}, {string} por {string} e {string} por {string}")
    public void oSistemaDeveExibirOsProdutosPorPorEPor(
            String produto1, String preco1,
            String produto2, String preco2,
            String produto3, String preco3
    ) {
        HomePage homePage = new HomePage(driver, wait);

        Assertions.assertTrue(homePage.produtoEstaVisivel(produto1), "Produto não visível: " + produto1);
        Assertions.assertEquals(preco1, homePage.obterPrecoDoProduto(produto1), "Preço incorreto para " + produto1);

        Assertions.assertTrue(homePage.produtoEstaVisivel(produto2), "Produto não visível: " + produto2);
        Assertions.assertEquals(preco2, homePage.obterPrecoDoProduto(produto2), "Preço incorreto para " + produto2);

        Assertions.assertTrue(homePage.produtoEstaVisivel(produto3), "Produto não visível: " + produto3);
        Assertions.assertEquals(preco3, homePage.obterPrecoDoProduto(produto3), "Preço incorreto para " + produto3);
    }

    @Entao("as imagens correspondentes de cada item devem ser renderizadas corretamente")
    public void asImagensCorrespondentesDeCadaItemDevemSerRenderizadasCorretamente() {
        HomePage homePage = new HomePage(driver, wait);

        Assertions.assertTrue(homePage.imagemDoProdutoRenderizada("Sauce Labs Backpack"));
        Assertions.assertTrue(homePage.imagemDoProdutoRenderizada("Sauce Labs Bike Light"));
        Assertions.assertTrue(homePage.imagemDoProdutoRenderizada("Sauce Labs Bolt T-Shirt"));

    }

}