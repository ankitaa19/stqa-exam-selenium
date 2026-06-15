package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.WaitHelper;

public class ExerciseLibraryPage {

    private final WebDriver driver;
    private final WaitHelper wait;

    private final By searchInput = By.cssSelector("input[placeholder='Search exercises, muscles, categories...']");

    public ExerciseLibraryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitHelper(driver);
    }

    public void waitForLibrary() {
        wait.textPresent("Exercise Library");
        wait.textPresent("tailored for your goal");
    }

    public void search(String query) {
        wait.visible(searchInput).clear();
        wait.visible(searchInput).sendKeys(query);
        wait.slowStep();
        wait.textPresent(query);
    }

    public String firstExerciseName() {
        return wait.firstMatching(
                By.cssSelector("main h3"),
                element -> !element.getText().trim().isEmpty()
        ).getText().trim();
    }

    public String firstExerciseCardText() {
        return wait.visible(By.xpath("(//main//h3[normalize-space()])[1]/ancestor::div[contains(@class,'cursor-pointer')][1]"))
                .getText();
    }

    public void openExercise(String exerciseName) {
        wait.firstMatching(
                By.cssSelector("h3"),
                element -> exerciseName.equalsIgnoreCase(element.getText().trim())
        ).click();
        wait.slowStep();
        wait.textPresent("Start");
        wait.textPresent("WHAT");
        wait.textPresent("WHY");
        wait.textPresent("HOW");
    }

    public String currentPageText() {
        return wait.visible(By.tagName("body")).getText();
    }
}
