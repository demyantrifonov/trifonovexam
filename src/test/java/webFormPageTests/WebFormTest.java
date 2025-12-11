package webFormPageTests;

import browser.Browser;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import pages.WebFormPage;

import static browser.Config.START_URL;

public class WebFormTest {
    private WebDriver driver;
    private WebFormPage webFormPage;

    @BeforeTest
    public void beforeTest() {
        driver = Browser.createDriver();
        webFormPage = new WebFormPage(driver);
        webFormPage.openURL(START_URL);
    }

    @Test
    public void testWebFormSubmission() {
        webFormPage.fillAllFieldsAndSubmit();

        Assert.assertTrue(webFormPage.isSuccessMessageDisplayed(),
                "Сообщение об успешной отправке не отображается");

        Assert.assertEquals(webFormPage.getSuccessMessageText(),
                "Form submitted",
                "Текст сообщения не соответствует ожидаемому");
    }

    @AfterTest
    public void afterTest() {
        if (driver != null) {
            driver.quit();
        }
    }
}