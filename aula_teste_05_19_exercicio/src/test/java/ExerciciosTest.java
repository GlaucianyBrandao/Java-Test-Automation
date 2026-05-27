import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

public class ExerciciosTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeEach
    void iniciar(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @AfterEach
    void finalizar(){
        driver.quit();
    }

    // EXERCÍCIO 1 — CTRL + A
    @Test
    void deveSelecionarApagarEDigitarNovoValor(){
        driver.get("https://the-internet.herokuapp.com/inputs");

        WebElement input = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.tagName("input"))
        );

        Actions actions = new Actions(driver);

        input.sendKeys("123");

        actions
                .click(input)
                .keyDown(Keys.CONTROL)
                .sendKeys("a")
                .keyUp(Keys.CONTROL)
                .sendKeys(Keys.DELETE)
                .sendKeys("999")
                .perform();

        assertEquals("999", input.getAttribute("value"));
    }

    // EXERCÍCIO 2 — MENU DINÂMICO
    @Test
    void deveFazerHoverEmMenu(){
        driver.get("https://jqueryui.com/menu/");

        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(0));

        Actions actions = new Actions(driver);

        WebElement enabled = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Enabled']"))
        );

        WebElement downloads = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Downloads']"))
        );

        actions.moveToElement(enabled).perform();
        actions.moveToElement(downloads).perform();

        assertTrue(downloads.isDisplayed());
    }

    // EXERCÍCIO 3 — DRAGGABLE
    @Test
    void deveArrastarElemento(){
        driver.get("https://jqueryui.com/draggable/");

        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(0));

        WebElement elemento = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("draggable"))
        );

        Actions actions = new Actions(driver);

        actions
                .clickAndHold(elemento)
                .moveByOffset(100, 100)
                .release()
                .perform();

        Point posicao = elemento.getLocation();

        assertTrue(posicao.getX() > 0);
        assertTrue(posicao.getY() > 0);
    }

    // EXERCÍCIO 4 — BOTÕES
    @Test
    void deveTestarBotoes(){
        driver.get("https://demoqa.com/buttons");

        Actions actions = new Actions(driver);

        // Double Click
        WebElement doubleClickBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("doubleClickBtn"))
        );

        actions.doubleClick(doubleClickBtn).perform();

        WebElement mensagemDouble = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("doubleClickMessage"))
        );

        assertTrue(mensagemDouble.getText().contains("You have done a double click"));

        // Right Click
        WebElement rightClickBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("rightClickBtn"))
        );

        actions.contextClick(rightClickBtn).perform();

        WebElement mensagemRight = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("rightClickMessage"))
        );

        assertTrue(mensagemRight.getText().contains("You have done a right click"));

        // Click normal
        WebElement clickBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Click Me']"))
        );

        // Scroll para evitar intercept
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", clickBtn);

        clickBtn.click();

        WebElement mensagemClick = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("dynamicClickMessage"))
        );

        assertTrue(mensagemClick.getText().contains("You have done a dynamic click"));
    }
}