package pages;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import utils.Log;
import utils.WaitHelper;

public class ReminderPage {

    private final WebDriver driver;
    private final WaitHelper wait;

    private final By allButtons = By.cssSelector("button");
    private final By timeInput = By.cssSelector("input[type='time']");

    public ReminderPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitHelper(driver);
    }

    public void waitForReminderSection() {
        wait.textPresent("Workout Reminders");
    }

    public void enableReminderIfNeeded() {
        Object enabled = ((JavascriptExecutor) driver)
                .executeScript("return localStorage.getItem('reminder-enabled');");

        if ("true".equals(String.valueOf(enabled)) && !driver.findElements(timeInput).isEmpty()) {
            Log.info("Reminder is already enabled.");
            return;
        }

        WebElement toggle = wait.firstMatching(
                allButtons,
                element -> {
                    String cssClass = element.getAttribute("class");
                    return element.getText().trim().isEmpty()
                            && cssClass != null
                            && cssClass.contains("rounded-full")
                            && cssClass.contains("relative");
                }
        );
        toggle.click();
        wait.visible(timeInput);
        wait.slowStep();
    }

    public String setNextWorkoutReminderTime() {
        enableReminderIfNeeded();
        String reminderTime = LocalTime.now()
                .plusHours(1)
                .withMinute(0)
                .format(DateTimeFormatter.ofPattern("HH:mm"));

        Log.info("Setting reminder time: " + reminderTime);
        WebElement input = wait.visible(timeInput);
        ((JavascriptExecutor) driver).executeScript(
                "const input = arguments[0];" +
                        "const value = arguments[1];" +
                        "const setter = Object.getOwnPropertyDescriptor(window.HTMLInputElement.prototype, 'value').set;" +
                        "setter.call(input, value);" +
                        "input.dispatchEvent(new Event('input', { bubbles: true }));" +
                        "input.dispatchEvent(new Event('change', { bubbles: true }));",
                input,
                reminderTime
        );
        wait.firstMatching(timeInput, element -> reminderTime.equals(element.getAttribute("value")));
        wait.slowStep();
        return reminderTime;
    }

    public void saveReminder() {
        wait.firstElementWithText(allButtons, "Save Changes").click();
        wait.textPresent("Settings saved!");
        wait.slowStep();
    }

    public boolean isReminderSaved(String expectedTime) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        Object enabled = js.executeScript("return localStorage.getItem('reminder-enabled');");
        Object time = js.executeScript("return localStorage.getItem('reminder-time');");
        return "true".equals(String.valueOf(enabled)) && expectedTime.equals(String.valueOf(time));
    }
}
