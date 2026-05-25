package pages;

import java.time.Duration;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import utils.Log;
import utils.WaitHelper;

public class DashboardPage {

    private final WebDriver driver;
    private final WaitHelper wait;

    private final By heading = By.cssSelector("main h1");
    private final By allButtons = By.cssSelector("button");
    private final By workoutMediaImages = By.cssSelector("main img[src*='img.youtube.com']");

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitHelper(driver);
    }

    public void waitForDashboard() {
        wait.visible(heading);
        wait.textPresent("Today's Workout");
        wait.textPresent("Today's Diet Plan");
    }

    public boolean isDashboardVisible() {
        try {
            String text = bodyText();
            return text.contains("Today's Workout")
                    && text.contains("Today's Diet Plan")
                    && text.contains("Goal:");
        } catch (Exception e) {
            Log.error("Dashboard visibility check failed: " + e.getMessage());
            return false;
        }
    }

    public boolean isUserLoggedIn() {
        Object token = ((JavascriptExecutor) driver)
                .executeScript("return localStorage.getItem('fitforge-auth-token');");
        return token != null && !token.toString().isBlank();
    }

    public boolean authScreenIsGone() {
        String text = bodyText();
        return !text.contains("Welcome back! Sign in to continue")
                && !text.contains("Create your account to get started");
    }

    public String getCurrentGoal() {
        Matcher matcher = Pattern.compile("Goal:\\s*([^\\n]+)").matcher(bodyText());
        return matcher.find() ? matcher.group(1).trim() : "";
    }

    public String getWorkoutSectionText() {
        return sectionText("Today's Workout", "Today's Diet Plan");
    }

    public String getDietSectionText() {
        return sectionText("Today's Diet Plan", null);
    }

    public String getDashboardText() {
        return bodyText();
    }

    public String getWorkoutMediaSources() {
        return driver.findElements(workoutMediaImages).stream()
                .filter(element -> element.isDisplayed() && element.getAttribute("src") != null)
                .map(element -> element.getAttribute("src"))
                .collect(Collectors.joining("|"));
    }

    public boolean isGoalShown(String goal) {
        return getCurrentGoal().equalsIgnoreCase(goal);
    }

    public boolean isReminderPersistedForDashboard(String expectedTime) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        Object enabled = js.executeScript("return localStorage.getItem('reminder-enabled');");
        Object time = js.executeScript("return localStorage.getItem('reminder-time');");
        return "true".equals(String.valueOf(enabled)) && expectedTime.equals(String.valueOf(time));
    }

    public void logout() {
        Log.info("Clicking Sign Out");
        wait.textNotPresent("Settings saved!");
        WebElement signOutButton = wait.firstElementWithText(allButtons, "Sign Out");
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({ block: 'center', inline: 'nearest' });",
                signOutButton
        );
        wait.pause(Duration.ofMillis(250));
        signOutButton.click();
    }

    private String sectionText(String start, String end) {
        String text = bodyText();
        int startIndex = text.indexOf(start);
        if (startIndex < 0) {
            return "";
        }

        int endIndex = end == null ? -1 : text.indexOf(end, startIndex + start.length());
        return endIndex > startIndex ? text.substring(startIndex, endIndex).trim() : text.substring(startIndex).trim();
    }

    private String bodyText() {
        return wait.visible(By.tagName("body")).getText();
    }
}
