package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.DashboardPage;
import pages.DietCalendarPage;
import pages.LoginPage;
import pages.SidebarPage;
import utils.Log;
import utils.TestConfig;

public class DietCalendarTest extends BaseTest {

    @Test(description = "TEST CASE 6: Diet calendar shows daily meal plan")
    public void dietCalendarShowsDailyMealPlan() {
        test = extent.createTest("TEST CASE 6: DIET CALENDAR SHOWS DAILY MEAL PLAN");

        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);
        SidebarPage sidebarPage = new SidebarPage(driver);
        DietCalendarPage dietCalendarPage = new DietCalendarPage(driver);

        loginPage.open();
        loginPage.openLoginScreenFromDefaultAuthPage();
        loginPage.login(TestConfig.TEST_USER_EMAIL, TestConfig.TEST_USER_PASSWORD);
        dashboardPage.waitForDashboard();

        sidebarPage.clickMenu("Diet Plan");
        dietCalendarPage.waitForDietPlan();
        captureCheckpoint("TC6_Diet_Calendar_Meal_Plan");

        String dietText = dietCalendarPage.currentPageText();
        Assert.assertTrue(dietText.contains("Diet Calendar"), "Diet Calendar heading should be visible");
        Assert.assertTrue(dietText.contains("Daily nutrition for"), "Diet page should show the active nutrition goal");
        Assert.assertTrue(dietText.contains("Breakfast"), "Diet page should show breakfast");
        Assert.assertTrue(dietText.contains("Lunch"), "Diet page should show lunch");
        Assert.assertTrue(dietText.contains("Dinner"), "Diet page should show dinner");
        Assert.assertTrue(dietText.contains("Snacks"), "Diet page should show snacks");
        Assert.assertTrue(dietText.contains("Hydration"), "Diet page should show hydration guidance");
        Assert.assertTrue(dietText.contains("Tip"), "Diet page should show daily nutrition tip");
        Assert.assertTrue(driver.getCurrentUrl().startsWith(TestConfig.BASE_URL), "URL should remain within FitForge app");

        Log.info("Diet calendar daily meal plan validated successfully.");
    }
}
