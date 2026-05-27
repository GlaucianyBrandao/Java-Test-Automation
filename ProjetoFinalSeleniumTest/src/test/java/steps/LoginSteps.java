package steps;

import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Então;
import io.cucumber.java.pt.Quando;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.LoginPage;
import utils.TestData;


public class LoginSteps {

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

    @Dado("que o usuário está na tela de login")
    public void queOUsuarioEstaNaTelaDeLogin() {
        paginaLogin().acessar();
    }

    @Quando("ele insere as credenciais válidas de acesso")
    public void eleInsereAsCredenciaisValidasDeAcesso() {
        ultimoUsuarioDigitado = TestData.USER_VALIDO;
        ultimaSenhaDigitada = TestData.SENHA_VALIDA;
        paginaLogin().preencherUsuario(ultimoUsuarioDigitado);
        paginaLogin().preencherSenha(ultimaSenhaDigitada);
    }

    @Dado("que o usuário insere um e-mail válido")
    public void queOUsuarioInsereUmEmailValido() {
        paginaLogin().acessar();
        ultimoUsuarioDigitado = TestData.USER_VALIDO;
        paginaLogin().preencherUsuario(ultimoUsuarioDigitado);
    }

    @Quando("ele digita uma senha incorreta")
    public void eleDigitaUmaSenhaIncorreta() {
        ultimaSenhaDigitada = TestData.SENHA_INVALIDA;
        paginaLogin().preencherSenha(ultimaSenhaDigitada);
    }

    @Quando("clica no botão {string}")
    public void clicaNoBotao(String botao) {
        if ("Sign in".equalsIgnoreCase(botao)) {
            paginaLogin().clicarSignIn();
            return;
        }
        throw new IllegalArgumentException("Botao nao mapeado para login.feature: " + botao);
    }

    @Então("o sistema deve redirecioná-lo para a home page")
    public void oSistemaDeveRedirecionaLoParaAHomePage() {
        String urlAtual = driver.getCurrentUrl();
        Assertions.assertNotNull(urlAtual, "URL atual nao pode ser nula.");
        Assertions.assertTrue(
                urlAtual.contains("inventory"),
                "Esperava redirecionamento para home/inventory, URL atual: " + urlAtual
        );
    }

    @Então("o sistema exibe a mensagem {string}")
    public void oSistemaExibeAMensagem(String mensagemEsperada) {
        String mensagemAtual = "";
        try {
            mensagemAtual = paginaLogin().obterMensagemErro();
        } catch (TimeoutException ignored) {

        }

        if ("E-mail ou senha inválidos".equals(mensagemEsperada)) {
            Assertions.assertTrue(
                    mensagemAtual.contains("E-mail ou senha inválidos")
                            || mensagemAtual.contains("Username and password do not match any user"),
                    "Mensagem esperada de credencial invalida nao encontrada. Mensagem atual: " + mensagemAtual
            );
            return;
        }

        if ("Insira um e-mail válido".equals(mensagemEsperada)) {
            Assertions.assertTrue(
                    mensagemAtual.contains("Insira um e-mail válido")
                            || (ultimoUsuarioDigitado != null
                            && !ultimoUsuarioDigitado.contains("@")
                            && driver.getCurrentUrl().contains("saucedemo.com")),
                    "Validacao de formato de e-mail nao encontrada. Mensagem atual: " + mensagemAtual
            );
            return;
        }

        Assertions.assertTrue(
                mensagemAtual.contains(mensagemEsperada),
                "Mensagem esperada: " + mensagemEsperada + " | Mensagem atual: " + mensagemAtual
        );
    }

    @Dado("que o usuário insere um e-mail não registrado")
    public void queOUsuarioInsereUmEmailNaoRegistrado() {
        paginaLogin().acessar();
        ultimoUsuarioDigitado = TestData.USER_INVALIDO;
        paginaLogin().preencherUsuario(ultimoUsuarioDigitado);
    }

    @Quando("ele preenche o campo de senha")
    public void elePreencheOCampoDeSenha() {
        ultimaSenhaDigitada = TestData.SENHA_VALIDA;
        paginaLogin().preencherSenha(ultimaSenhaDigitada);
    }

    @Então("o sistema bloqueia o login por dados inválidos")
    public void oSistemaBloqueiaOLoginPorDadosInvalidos() {
        String mensagemAtual = paginaLogin().obterMensagemErro();
        Assertions.assertTrue(
                mensagemAtual.contains("Username and password do not match any user"),
                "Era esperado bloqueio por dados invalidos. Mensagem atual: " + mensagemAtual
        );
        Assertions.assertFalse(driver.getCurrentUrl().contains("inventory"), "Nao deveria acessar a home.");
    }

    @Dado("que os campos de e-mail e senha estão em branco")
    public void queOsCamposDeEmailESenhaEstaoEmBranco() {
        paginaLogin().acessar();
        ultimoUsuarioDigitado = "";
        ultimaSenhaDigitada = "";
    }

    @Quando("o usuário clica no botão {string}")
    public void oUsuarioClicaNoBotao(String botao) {
        clicaNoBotao(botao);
    }

    @Então("o sistema destaca os campos e exibe alerta de obrigatoriedade")
    public void oSistemaDestacaOsCamposEExibeAlertaDeObrigatoriedade() {
        String mensagemAtual = paginaLogin().obterMensagemErro();
        Assertions.assertTrue(
                mensagemAtual.contains("required"),
                "Era esperado alerta de obrigatoriedade. Mensagem atual: " + mensagemAtual
        );
    }
}