package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import pages.base.BasePage;

public class WebFormPage extends BasePage {
    public WebFormPage(WebDriver driver) {
        super(driver);
    }

    private static final By TEXT_INPUT = By.xpath("//input[@id='my-text-id']");
    private static final By PASSWORD_INPUT = By.xpath("//input[@name='my-password']");
    private static final By TEXTAREA = By.xpath("//textarea[@name='my-textarea']");
    private static final By CHECKBOX_1 = By.xpath("//input[@id='my-check-1']");
    private static final By CHECKBOX_2 = By.xpath("//input[@id='my-check-2']");
    private static final By DEFAULT_RADIO = By.xpath("//input[@id='my-radio-2']");
    private static final By DROPDOWN_SELECT = By.xpath("//select[@name='my-select']");
    private static final By DROPDOWN_DATALIST = By.xpath("//input[@list='my-options']");
    private static final By DATALIST_SEATTLE = By.xpath("//option[@value='Seattle']");
    private static final By SUBMIT_BUTTON = By.xpath("//button[@type='submit']");
    private static final By SUCCESS_MESSAGE = By.xpath("//h1[contains(text(), 'Form submitted')]");

    public void setTextInput(String text) {
        driver.findElement(TEXT_INPUT).sendKeys(text);
    }

    public void setPassword(String password) {
        driver.findElement(PASSWORD_INPUT).sendKeys(password);
    }

    public void setTextarea(String text) {
        driver.findElement(TEXTAREA).sendKeys(text);
    }

    public void setCheckbox1(boolean state) {
        WebElement checkbox = driver.findElement(CHECKBOX_1);
        if (checkbox.isSelected() != state) {
            checkbox.click();
        }
    }

    public void setCheckbox2(boolean state) {
        WebElement checkbox = driver.findElement(CHECKBOX_2);
        if (checkbox.isSelected() != state) {
            checkbox.click();
        }
    }

    public void selectDefaultRadio() {
        driver.findElement(DEFAULT_RADIO).click();
    }

    public void selectDropdownValue(String value) {
        WebElement dropdown = driver.findElement(DROPDOWN_SELECT);
        Select select = new Select(dropdown);
        select.selectByVisibleText(value);
    }

    public void selectDatalistValue(String value) {
        driver.findElement(DROPDOWN_DATALIST).sendKeys(value);
        driver.findElement(DATALIST_SEATTLE).click();
    }

    public void clickSubmit() {
        driver.findElement(SUBMIT_BUTTON).click();
    }

    public boolean isSuccessMessageDisplayed() {
        try {
            return driver.findElement(SUCCESS_MESSAGE).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getSuccessMessageText() {
        return driver.findElement(SUCCESS_MESSAGE).getText();
    }

    public void fillAllFieldsAndSubmit() {
        setTextInput("Трифонов Демьян Владимирович");
        setPassword("password");
        setTextarea("Трифонов Демьян Владимирович");

        setCheckbox1(true);
        setCheckbox2(true);

        selectDefaultRadio();

        selectDropdownValue("Two");
        selectDatalistValue("Seattle");

        clickSubmit();
    }
}