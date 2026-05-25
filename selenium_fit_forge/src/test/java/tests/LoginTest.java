package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.DashboardPage;
import pages.LoginPage;
import utils.Log;
import utils.TestConfig;

public class LoginTest extends BaseTest {

    @Test(description = "TEST CASE 1: Login flow")
    public void loginFlow() {
        test = extent.createTest("TEST CASE 1: LOGIN FLOW");

        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);

        loginPage.open();
        loginPage.openLoginScreenFromDefaultAuthPage();
        loginPage.login(TestConfig.TEST_USER_EMAIL, TestConfig.TEST_USER_PASSWORD);

        dashboardPage.waitForDashboard();
        captureCheckpoint("TC1_Login_Dashboard");

        Assert.assertTrue(dashboardPage.isDashboardVisible(), "Dashboard should be visible after login");
        Assert.assertTrue(dashboardPage.isUserLoggedIn(), "JWT should be stored after login");
        Assert.assertTrue(dashboardPage.authScreenIsGone(), "Auth screen should no longer be visible");
        Assert.assertTrue(driver.getCurrentUrl().startsWith(TestConfig.BASE_URL), "URL should remain within FitForge app");

        Log.info("Login flow validated successfully.");
    }
}
