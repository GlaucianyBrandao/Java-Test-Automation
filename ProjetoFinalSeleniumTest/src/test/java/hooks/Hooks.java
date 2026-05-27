package hooks;

import factory.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import steps.HomeSteps;
import steps.LoginSteps;
import utils.ScreenshotUtil;

import java.time.Duration;

public class Hooks {

    private WebDriver driver;
    private WebDriverWait wait;

    @Before
    public void beforeScenario() {
        driver = DriverFactory.criarDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        LoginSteps.setDriver(driver);
        LoginSteps.setWait(wait);

        HomeSteps.setDriver(driver);
        HomeSteps.setWait(wait);
    }

    @After
    public void afterScenario(Scenario scenario) {
        // Captura screenshot se o cenário falhou
        if (scenario.isFailed() && driver != null) {
            ScreenshotUtil.tirarScreenshot(driver, scenario.getName());
        }

        // Fecha o driver
        if (driver != null) {
            driver.quit();
        }
    }
}
