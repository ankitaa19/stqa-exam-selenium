package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.DashboardPage;
import pages.LoginPage;
import pages.ReminderPage;
import pages.SidebarPage;
import utils.Log;
import utils.TestConfig;

public class ReminderTest extends BaseTest {

    @Test(description = "TEST CASE 3: Set reminder and logout")
    public void setReminderAndLogout() {
        test = extent.createTest("TEST CASE 3: SET REMINDER + LOGOUT");

        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);
        SidebarPage sidebarPage = new SidebarPage(driver);
        ReminderPage reminderPage = new ReminderPage(driver);

        loginPage.open();
        loginPage.openLoginScreenFromDefaultAuthPage();
        loginPage.login(TestConfig.TEST_USER_EMAIL, TestConfig.TEST_USER_PASSWORD);
        dashboardPage.waitForDashboard();

        sidebarPage.goToUserProfile();
        reminderPage.waitForReminderSection();
        String reminderTime = reminderPage.setNextWorkoutReminderTime();
        reminderPage.saveReminder();
        captureCheckpoint("TC3_Reminder_Saved");

        Assert.assertTrue(reminderPage.isReminderSaved(reminderTime), "Reminder settings should be saved in browser state");

        sidebarPage.goToDashboard();
        dashboardPage.waitForDashboard();
        captureCheckpoint("TC3_Dashboard_Reminder_State");
        Assert.assertTrue(
                dashboardPage.isReminderPersistedForDashboard(reminderTime),
                "Saved reminder state should be available after returning to Dashboard"
        );

        dashboardPage.logout();
        loginPage.waitForLoginScreen();
        captureCheckpoint("TC3_Logged_Out_Login_Screen");

        Assert.assertTrue(loginPage.isLoginVisible(), "Login screen should be visible after logout");
        Assert.assertFalse(dashboardPage.isUserLoggedIn(), "JWT should be cleared after logout");

        Log.info("Reminder saved and logout validated successfully.");
    }
}
