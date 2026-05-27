package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.TestData;

public class LoginPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By usernameInput = By.id("user-name");
    private final By passwordInput = By.id("password");
    private final By signInButton = By.id("login-button");
    private final By errorMessage = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void acessar() {
        driver.get(TestData.URL);
    }

    public void preencherUsuario(String usuario) {
        WebElement user = wait.until(ExpectedConditions.visibilityOfElementLocated(usernameInput));
        user.clear();
        user.sendKeys(usuario);
    }

    public void preencherSenha(String senha) {
        WebElement pass = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput));
        pass.clear();
        pass.sendKeys(senha);
    }

    public void clicarSignIn() {
        wait.until(ExpectedConditions.elementToBeClickable(signInButton)).click();
    }

    public String obterMensagemErro() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage)).getText();
    }


}