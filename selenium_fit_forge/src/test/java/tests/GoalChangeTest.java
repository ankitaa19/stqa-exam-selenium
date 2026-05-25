package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.DashboardPage;
import pages.LoginPage;
import pages.ProfilePage;
import pages.SidebarPage;
import utils.Log;
import utils.TestConfig;

public class GoalChangeTest extends BaseTest {

    @Test(description = "TEST CASE 2: Change goal from user profile")
    public void changeGoalFromUserProfile() {
        test = extent.createTest("TEST CASE 2: CHANGE GOAL FROM USER PROFILE");

        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);
        SidebarPage sidebarPage = new SidebarPage(driver);
        ProfilePage profilePage = new ProfilePage(driver);

        loginPage.open();
        loginPage.openLoginScreenFromDefaultAuthPage();
        loginPage.login(TestConfig.TEST_USER_EMAIL, TestConfig.TEST_USER_PASSWORD);
        dashboardPage.waitForDashboard();

        String beforeGoal = dashboardPage.getCurrentGoal();
        String beforeWorkout = dashboardPage.getWorkoutSectionText();
        String beforeWorkoutMedia = dashboardPage.getWorkoutMediaSources();
        String beforeDiet = dashboardPage.getDietSectionText();
        captureCheckpoint("TC2_Before_Goal_Change");

        sidebarPage.clickMenu("Exercises");
        String beforeExerciseLibrary = sidebarPage.currentPageText();
        sidebarPage.clickMenu("Diet Plan");
        String beforeDietCalendar = sidebarPage.currentPageText();
        sidebarPage.goToDashboard();

        sidebarPage.visitPrimaryMenusWithDwell();
        sidebarPage.goToUserProfile();
        profilePage.waitForProfile();

        Assert.assertTrue(profilePage.getAvailableGoals().size() >= 2, "At least two goal options should be available");
        String targetGoal = profilePage.selectDifferentGoal();
        profilePage.saveProfile();
        captureCheckpoint("TC2_Profile_Goal_Saved");

        sidebarPage.goToDashboard();
        dashboardPage.waitForDashboard();
        captureCheckpoint("TC2_Dashboard_After_Goal_Change");

        Assert.assertTrue(dashboardPage.isGoalShown(targetGoal), "Dashboard should show updated goal: " + targetGoal);
        Assert.assertNotEquals(dashboardPage.getCurrentGoal(), beforeGoal, "Goal should change from previous value");

        String afterWorkout = dashboardPage.getWorkoutSectionText();
        String afterWorkoutMedia = dashboardPage.getWorkoutMediaSources();
        String afterDiet = dashboardPage.getDietSectionText();
        Assert.assertTrue(
                !beforeWorkout.equals(afterWorkout) || !beforeDiet.equals(afterDiet),
                "Workout or diet content should change after goal update"
        );
        Assert.assertNotEquals(
                afterWorkoutMedia,
                beforeWorkoutMedia,
                "Workout video thumbnail sources should change after goal update"
        );

        sidebarPage.clickMenu("Exercises");
        String afterExerciseLibrary = sidebarPage.currentPageText();
        Assert.assertNotEquals(afterExerciseLibrary, beforeExerciseLibrary, "Exercise Library content should update for new goal");

        sidebarPage.clickMenu("Diet Plan");
        String afterDietCalendar = sidebarPage.currentPageText();
        Assert.assertNotEquals(afterDietCalendar, beforeDietCalendar, "Diet Calendar content should update for new goal");

        sidebarPage.visitPrimaryMenusWithDwell();
        Assert.assertTrue(driver.getPageSource().contains("FitForge"), "Application should remain usable after revisiting menus");

        Log.info("Goal changed from [" + beforeGoal + "] to [" + targetGoal + "] and updated content was validated.");
    }
}
