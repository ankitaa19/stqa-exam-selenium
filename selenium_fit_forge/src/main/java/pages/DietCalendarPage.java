package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.WaitHelper;

public class DietCalendarPage {

    private final WebDriver driver;
    private final WaitHelper wait;

    public DietCalendarPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitHelper(driver);
    }

    public void waitForDietPlan() {
        wait.textPresent("Diet Calendar");
        wait.textPresent("Daily nutrition for");
        wait.textPresent("Breakfast");
        wait.textPresent("Lunch");
        wait.textPresent("Dinner");
        wait.textPresent("Snacks");
        wait.textPresent("Hydration");
        wait.textPresent("Tip");
        wait.slowStep();
    }

    public String currentPageText() {
        return wait.visible(By.tagName("body")).getText();
    }
}
