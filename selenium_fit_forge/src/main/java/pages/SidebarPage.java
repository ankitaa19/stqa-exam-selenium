package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import utils.Log;
import utils.TestConfig;
import utils.WaitHelper;

public class SidebarPage {

    private static final List<String> PRIMARY_MENU_ITEMS = List.of(
            "Dashboard",
            "Exercises",
            "My Workouts",
            "Diet Plan",
            "Progress",
            "History",
            "Achievements",
            "BMI"
    );

    private final WebDriver driver;
    private final WaitHelper wait;

    private final By desktopLinks = By.cssSelector("aside a");

    public SidebarPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitHelper(driver);
    }

    public void goToDashboard() {
        clickMenu("Dashboard");
        waitForPage("Today's Workout");
    }

    public void goToUserProfile() {
        clickMenu("Settings");
        waitForPage("Settings");
    }

    public void clickMenu(String label) {
        Log.info("Opening sidebar menu: " + label);
        WebElement link = wait.firstElementWithText(desktopLinks, label);
        wait.slowStep();
        link.click();
        wait.pageReady();
        wait.slowStep();
    }

    public void visitAllMenusWithDwell() {
        visitMenusWithDwell(PRIMARY_MENU_ITEMS);
        goToUserProfile();
        wait.pause(TestConfig.MENU_DWELL_TIME);
    }

    public void visitPrimaryMenusWithDwell() {
        visitMenusWithDwell(PRIMARY_MENU_ITEMS);
    }

    public String currentPageText() {
        return wait.visible(By.tagName("body")).getText();
    }

    public void waitForText(String text) {
        wait.textPresent(text);
    }

    private void visitMenusWithDwell(List<String> labels) {
        for (String label : labels) {
            clickMenu(label);
            waitForExpectedPage(label);
            wait.pause(TestConfig.MENU_DWELL_TIME);
        }
    }

    private void waitForExpectedPage(String label) {
        switch (label) {
            case "Dashboard":
                waitForPage("Today's Workout");
                break;
            case "My Workouts":
                waitForPage("Custom Workouts");
                break;
            case "Diet Plan":
                waitForPage("Diet Calendar");
                break;
            case "BMI":
                waitForPage("BMI Calculator");
                break;
            default:
                waitForPage(label);
                break;
        }
    }

    private void waitForPage(String text) {
        wait.textPresent(text);
    }
}
