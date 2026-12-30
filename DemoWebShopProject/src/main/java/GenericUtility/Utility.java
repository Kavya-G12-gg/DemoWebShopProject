package GenericUtility;

import java.time.Duration;

import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.*;

public class Utility {

    WebDriver driver;
    WebDriverWait wait;

    public Utility(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(
            driver, Duration.ofSeconds(15)
        );

        // Retry while the page is reloading or something covers the element
        wait.ignoring(StaleElementReferenceException.class)
            .ignoring(ElementClickInterceptedException.class)
            .ignoring(NoSuchElementException.class);
    }

    public void click(WebElement element) {

        wait.until(d -> {
            WebElement ready =
                ExpectedConditions.elementToBeClickable(element).apply(d);
            if (ready == null) {
                return false;
            }
            ready.click();
            return true;
        });
    }

    public void sendKeys(WebElement element, String value) {

        wait.until(
            ExpectedConditions.visibilityOf(element)
        );

        element.clear();
        element.sendKeys(value);
    }

    public String getText(WebElement element) {

        return wait.until(
            ExpectedConditions.visibilityOf(element)
        ).getText();
    }

    public boolean isDisplayed(WebElement element) {

        try {
            return wait.until(
                ExpectedConditions.visibilityOf(element)
            ).isDisplayed();

        } catch (Exception e) {
            return false;
        }
    }

    public void selectDropdown(
            WebElement element, String value) {

        // Retries until the option has loaded (e.g. State after Country)
        wait.until(d -> {
            new Select(element).selectByVisibleText(value);
            return true;
        });
    }
}