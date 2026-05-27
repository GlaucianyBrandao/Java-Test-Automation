package factory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverFactory {

    public static WebDriver criarDriver() {

        String browser = System.getProperty("browser", "chrome");

        switch (browser) {
            case "chrome":
                return new ChromeDriver();

            default:
                throw new IllegalArgumentException("Browser inválido: " + browser);
        }
    }
}