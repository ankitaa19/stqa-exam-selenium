package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.BmiPage;
import pages.DashboardPage;
import pages.LoginPage;
import pages.SidebarPage;
import utils.Log;
import utils.TestConfig;

public class BmiCalculatorTest extends BaseTest {

    @Test(description = "TEST CASE 5: BMI calculator returns correct category")
    public void bmiCalculatorReturnsCorrectCategory() {
        test = extent.createTest("TEST CASE 5: BMI CALCULATOR RETURNS CORRECT CATEGORY");

        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);
        SidebarPage sidebarPage = new SidebarPage(driver);
        BmiPage bmiPage = new BmiPage(driver);

        loginPage.open();
        loginPage.openLoginScreenFromDefaultAuthPage();
        loginPage.login(TestConfig.TEST_USER_EMAIL, TestConfig.TEST_USER_PASSWORD);
        dashboardPage.waitForDashboard();

        sidebarPage.clickMenu("BMI");
        bmiPage.waitForCalculator();
        bmiPage.calculate("70", "175");
        bmiPage.waitForResult("22.9");
        captureCheckpoint("TC5_BMI_Calculation_Result");

        String resultText = bmiPage.getResultText();
        Assert.assertTrue(resultText.contains("22.9"), "BMI for 70kg and 175cm should be shown as 22.9");
        Assert.assertTrue(resultText.contains("Normal"), "BMI result should be categorized as Normal");
        Assert.assertTrue(driver.getCurrentUrl().startsWith(TestConfig.BASE_URL), "URL should remain within FitForge app");

        Log.info("BMI calculator validated successfully.");
    }
}
