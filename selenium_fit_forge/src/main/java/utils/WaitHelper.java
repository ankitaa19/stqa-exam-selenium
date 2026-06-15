package utils;

import java.time.Duration;
import java.util.List;
import java.util.function.Predicate;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitHelper {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public WaitHelper(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(TestConfig.EXPLICIT_WAIT));
    }

    public WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement clickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public boolean textPresent(String text) {
        return wait.until(ExpectedConditions.textToBePresentInElementLocated(By.tagName("body"), text));
    }

    public boolean textNotPresent(String text) {
        return wait.until(ExpectedConditions.not(
                ExpectedConditions.textToBePresentInElementLocated(By.tagName("body"), text)
        ));
    }

    public void pageReady() {
        wait.until(driver -> ((JavascriptExecutor) driver)
                .executeScript("return document.readyState")
                .equals("complete"));
    }

    public WebElement firstElementWithText(By locator, String text) {
        return wait.until(driver -> {
            List<WebElement> elements = driver.findElements(locator);
            return elements.stream()
                    .filter(WebElement::isDisplayed)
                    .filter(element -> text.equalsIgnoreCase(element.getText().trim()))
                    .findFirst()
                    .orElse(null);
        });
    }

    public WebElement firstMatching(By locator, Predicate<WebElement> predicate) {
        return wait.until(driver -> driver.findElements(locator).stream()
                .filter(WebElement::isDisplayed)
                .filter(predicate)
                .findFirst()
                .orElse(null));
    }

    public void pause(Duration duration) {
        try {
            Thread.sleep(duration.toMillis());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Pause interrupted", e);
        }
    }

    public void pauseSeconds(long seconds) {
        pause(Duration.ofSeconds(seconds));
    }

    public void slowStep() {
        pause(TestConfig.ACTION_DELAY);
    }
}
