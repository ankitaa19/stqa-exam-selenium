package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import utils.WaitHelper;

public class BmiPage {

    private final WebDriver driver;
    private final WaitHelper wait;

    private final By numberInputs = By.cssSelector("input[type='number']");
    private final By allButtons = By.cssSelector("button");

    public BmiPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitHelper(driver);
    }

    public void waitForCalculator() {
        wait.textPresent("BMI Calculator");
        wait.textPresent("Weight (kg)");
        wait.textPresent("Height (cm)");
    }

    public void calculate(String weightKg, String heightCm) {
        List<WebElement> inputs = driver.findElements(numberInputs);
        if (inputs.size() < 2) {
            throw new IllegalStateException("BMI calculator should have weight and height inputs");
        }

        inputs.get(0).clear();
        inputs.get(0).sendKeys(weightKg);
        inputs.get(1).clear();
        inputs.get(1).sendKeys(heightCm);
        wait.slowStep();
        wait.firstElementWithText(allButtons, "Calculate BMI").click();
        wait.slowStep();
    }

    public void waitForResult(String expectedBmi) {
        wait.textPresent(expectedBmi);
    }

    public String getResultText() {
        return wait.visible(By.tagName("body")).getText();
    }
}
