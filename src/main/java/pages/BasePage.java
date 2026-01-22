package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {

    protected static WebDriver driver;
    protected static WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);

    }

    protected static WebElement findElementByXpath(String xpath, int timeoutSeconds) {

        try {
            WebDriverWait customWait =
                    new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));

            return customWait.until(
                    ExpectedConditions.presenceOfElementLocated(By.xpath(xpath))
            );

        } catch (TimeoutException e) {
            return null;
        }
    }
    protected static void click(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
        element.click();
    }

    protected static void sendText(WebElement element, String texto) {
        wait.until(ExpectedConditions.visibilityOf(element));
        element.clear();
        element.sendKeys(texto);
    }


}