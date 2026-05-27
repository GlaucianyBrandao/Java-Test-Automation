package utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotUtil {

    private static final String SCREENSHOT_DIR = "target/screenshots";

    public static void tirarScreenshot(WebDriver driver, String nomeDoTeste) {
        try {

            Path dir = Paths.get(SCREENSHOT_DIR);
            if (!Files.exists(dir)) {
                Files.createDirectories(dir);
            }


            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
            String nomeArquivo = nomeDoTeste.replaceAll("[^a-zA-Z0-9-_]", "_") + "_" + timestamp + ".png";


            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Path dest = Paths.get(SCREENSHOT_DIR, nomeArquivo);

            Files.copy(src.toPath(), dest, StandardCopyOption.REPLACE_EXISTING);

            System.out.println("Screenshot salvo em: " + dest.toAbsolutePath());

        } catch (IOException e) {
            System.err.println("Erro ao tirar screenshot: " + e.getMessage());
            e.printStackTrace();
        }
    }

}
