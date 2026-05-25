package utils;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

/**
 * ExtentReportManager - Manages Extent Reports for test execution
 * Handles report creation, screenshot capture, and report generation
 */
public class ExtentReportManager {

    private static ExtentReports extent;
    private static String reportPath;

    /**
     * Initialize ExtentReports instance
     */
    public static ExtentReports getReportInstance() {
        if (extent == null) {
            String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
            reportPath = TestConfig.REPORT_PATH + "ExtentReport_" + timestamp + ".html";
            new File(TestConfig.REPORT_PATH).mkdirs();

            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
            sparkReporter.config().setReportName("FitForge Test Automation Report");
            sparkReporter.config().setDocumentTitle("FitForge - Selenium Automation Tests");

            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);
            extent.setSystemInfo("Environment", "QA");
            extent.setSystemInfo("Application", "FitForge");
            extent.setSystemInfo("Base URL", TestConfig.BASE_URL);
            extent.setSystemInfo("Browser", TestConfig.BROWSER_TYPE);

            Log.info("ExtentReport initialized: " + reportPath);
        }
        return extent;
    }

    /**
     * Capture screenshot and save to file
     */
    public static String captureScreenshot(WebDriver driver, String screenshotName) {
        try {
            File file = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
            String screenshotPath = TestConfig.SCREENSHOT_PATH + screenshotName + "_" + timestamp + ".png";

            new File(TestConfig.SCREENSHOT_PATH).mkdirs();
            FileUtils.copyFile(file, new File(screenshotPath));
            Log.info("Screenshot captured: " + screenshotPath);

            return screenshotPath;
        } catch (Exception e) {
            Log.error("Error capturing screenshot: " + e.getMessage());
            return null;
        }
    }

}
