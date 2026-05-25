package tests;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;

import utils.DriverFactory;
import utils.ExtentReportManager;
import utils.Log;
import utils.TestConfig;

public class BaseTest {

    protected WebDriver driver;
    protected static ExtentReports extent;
    protected ExtentTest test;

    @BeforeSuite
    public void setupReport() {
        Log.info("========== SETTING UP FITFORGE SELENIUM SUITE ==========");
        Log.info("Detected frontend URL: " + TestConfig.BASE_URL);
        Log.info("Detected API URL: " + TestConfig.API_BASE_URL);
        extent = ExtentReportManager.getReportInstance();
    }

    @AfterSuite
    public void teardownReport() {
        Log.info("========== CLOSING FITFORGE SELENIUM SUITE ==========");
        if (extent != null) {
            extent.flush();
        }
    }

    @BeforeMethod
    public void setUp() {
        driver = DriverFactory.createDriver();
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        try {
            if (driver != null && test != null) {
                String status = result.getStatus() == ITestResult.SUCCESS ? "PASSED" : "FAILED";
                String screenshot = ExtentReportManager.captureScreenshot(
                        driver,
                        result.getName() + "_" + status
                );

                if (screenshot != null) {
                    if (result.getStatus() == ITestResult.SUCCESS) {
                        test.pass(
                                "Test passed",
                                MediaEntityBuilder.createScreenCaptureFromPath(screenshot).build()
                        );
                    } else {
                        test.fail(
                                "Test failed",
                                MediaEntityBuilder.createScreenCaptureFromPath(screenshot).build()
                        );
                    }
                }
            }
        } catch (Exception e) {
            Log.error("Screenshot handling failed: " + e.getMessage());
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }

    protected String captureCheckpoint(String screenshotName) {
        String screenshot = ExtentReportManager.captureScreenshot(driver, screenshotName);
        if (screenshot != null && test != null) {
            test.info(
                    "Checkpoint: " + screenshotName,
                    MediaEntityBuilder.createScreenCaptureFromPath(screenshot).build()
            );
        }
        return screenshot;
    }
}
