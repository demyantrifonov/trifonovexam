package browser;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;

import static browser.Config.BROWSER_TYPE;
import static browser.Config.WAIT;

public class Browser {
    public static WebDriver createDriver() {
        WebDriver driver;

        if ("chrome".equals(BROWSER_TYPE)) {
            driver = new ChromeDriver();
        } else {
            System.out.println("Некорректный браузер: " + BROWSER_TYPE);
            driver = new ChromeDriver();
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(WAIT));

        return driver;
    }
}