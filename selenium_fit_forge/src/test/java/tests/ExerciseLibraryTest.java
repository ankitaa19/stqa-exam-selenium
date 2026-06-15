package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.DashboardPage;
import pages.ExerciseLibraryPage;
import pages.LoginPage;
import pages.SidebarPage;
import utils.Log;
import utils.TestConfig;

public class ExerciseLibraryTest extends BaseTest {

    @Test(description = "TEST CASE 4: Exercise library search and exercise details")
    public void exerciseLibrarySearchAndDetails() {
        test = extent.createTest("TEST CASE 4: EXERCISE LIBRARY SEARCH AND EXERCISE DETAILS");

        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);
        SidebarPage sidebarPage = new SidebarPage(driver);
        ExerciseLibraryPage exerciseLibraryPage = new ExerciseLibraryPage(driver);

        loginPage.open();
        loginPage.openLoginScreenFromDefaultAuthPage();
        loginPage.login(TestConfig.TEST_USER_EMAIL, TestConfig.TEST_USER_PASSWORD);
        dashboardPage.waitForDashboard();

        sidebarPage.clickMenu("Exercises");
        exerciseLibraryPage.waitForLibrary();
        exerciseLibraryPage.search("Squats");
        captureCheckpoint("TC4_Exercise_Search_Result");

        String searchText = exerciseLibraryPage.currentPageText();
        Assert.assertTrue(searchText.contains("Squats"), "Exercise search should show Squats");

        String exerciseName = exerciseLibraryPage.firstExerciseName();
        String cardText = exerciseLibraryPage.firstExerciseCardText();
        Assert.assertTrue(
                exerciseName.toLowerCase().contains("squats"),
                "Exercise search should return a Squats-related exercise"
        );
        Assert.assertTrue(
                cardText.matches("(?s).*(Cardio|Strength|Lower Body|Upper Body|Core|Mobility|Balance|Flexibility|Yoga).*"),
                "Exercise card should show a category"
        );

        exerciseLibraryPage.openExercise(exerciseName);
        captureCheckpoint("TC4_Exercise_Details_Open");

        String detailsText = exerciseLibraryPage.currentPageText();
        String normalizedDetailsText = detailsText.toLowerCase();
        Assert.assertTrue(detailsText.contains(exerciseName), "Exercise detail dialog should show selected exercise name");
        Assert.assertTrue(detailsText.contains("Start"), "Exercise detail dialog should show timer start control");
        Assert.assertTrue(normalizedDetailsText.contains("what"), "Exercise detail dialog should explain what the exercise is");
        Assert.assertTrue(driver.getCurrentUrl().startsWith(TestConfig.BASE_URL), "URL should remain within FitForge app");

        Log.info("Exercise library search and details validated successfully.");
    }
}
