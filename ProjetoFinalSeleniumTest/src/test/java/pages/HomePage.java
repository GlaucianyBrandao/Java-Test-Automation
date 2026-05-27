package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    private final WebDriver driver;
    private final WebDriverWait wait;


    public HomePage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public boolean produtoEstaVisivel(String nomeProduto) {
        By nomeLocator = By.xpath(
            "//div[contains(@class,'inventory_item_name') and normalize-space()='" + nomeProduto + "']"
        );
        WebElement nomeEl = wait.until(ExpectedConditions.visibilityOfElementLocated(nomeLocator));
        return nomeEl.isDisplayed();
    }

    public String obterPrecoDoProduto(String nomeProduto) {
        By precoLocator = By.xpath(
            "//div[contains(@class,'inventory_item')]" +
            "[.//div[contains(@class,'inventory_item_name') and normalize-space()='" + nomeProduto + "']]" +
            "//div[contains(@class,'inventory_item_price')]"
        );
        WebElement precoEl = wait.until(ExpectedConditions.visibilityOfElementLocated(precoLocator));
        return precoEl.getText().trim();
    }

    public boolean imagemDoProdutoRenderizada(String nomeProduto) {
        By imagemLocator = By.xpath(
            "//div[contains(@class,'inventory_item')]" +
            "[.//div[contains(@class,'inventory_item_name') and normalize-space()='" + nomeProduto + "']]" +
            "//img"
        );

        WebElement img = wait.until(ExpectedConditions.visibilityOfElementLocated(imagemLocator));
        if (!img.isDisplayed()) {
            return false;
        }

        Object naturalWidth = ((JavascriptExecutor) driver)
            .executeScript("return arguments[0].naturalWidth;", img);

        return naturalWidth instanceof Long && ((Long) naturalWidth) > 0;
    }


}