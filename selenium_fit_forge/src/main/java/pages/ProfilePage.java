package pages;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import utils.Log;
import utils.WaitHelper;

public class ProfilePage {

    private static final Set<String> GOALS = Set.of(
            "Weight Loss",
            "Muscle Gain",
            "Flexibility",
            "Endurance",
            "General Fitness"
    );

    private final WebDriver driver;
    private final WaitHelper wait;

    private final By allButtons = By.cssSelector("button");

    public ProfilePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitHelper(driver);
    }

    public void waitForProfile() {
        wait.textPresent("Settings");
        wait.textPresent("Fitness Goal");
    }

    public List<String> getAvailableGoals() {
        List<String> available = new ArrayList<>();
        for (WebElement button : driver.findElements(allButtons)) {
            String text = button.getText().trim();
            if (button.isDisplayed() && GOALS.contains(text)) {
                available.add(text);
            }
        }
        return available;
    }

    public String getSelectedGoal() {
        for (WebElement button : driver.findElements(allButtons)) {
            String text = button.getText().trim();
            String cssClass = button.getAttribute("class");
            if (button.isDisplayed()
                    && GOALS.contains(text)
                    && cssClass != null
                    && cssClass.contains("bg-primary")) {
                return text;
            }
        }
        return "";
    }

    public String selectDifferentGoal() {
        String currentGoal = getSelectedGoal();
        List<String> goals = getAvailableGoals();

        if (goals.size() < 2) {
            throw new IllegalStateException("Need at least two goal options. Found: " + goals);
        }

        String targetGoal = "Weight Loss".equals(currentGoal) ? "Muscle Gain" : "Weight Loss";
        if (!goals.contains(targetGoal)) {
            targetGoal = goals.stream()
                    .filter(goal -> !goal.equals(currentGoal))
                    .findFirst()
                    .orElseThrow(() -> new IllegalStateException("No alternate goal found"));
        }

        Log.info("Changing goal from [" + currentGoal + "] to [" + targetGoal + "]");
        wait.firstElementWithText(allButtons, targetGoal).click();
        wait.slowStep();
        return targetGoal;
    }

    public void saveProfile() {
        wait.firstElementWithText(allButtons, "Save Changes").click();
        wait.textPresent("Settings saved!");
        wait.slowStep();
    }
}
