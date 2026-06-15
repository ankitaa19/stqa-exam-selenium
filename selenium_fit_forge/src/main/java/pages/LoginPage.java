package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.Log;
import utils.TestConfig;
import utils.WaitHelper;

public class LoginPage {

    private final WebDriver driver;
    private final WaitHelper wait;

    private final By emailInput = By.cssSelector("input[type='email']");
    private final By passwordInput = By.cssSelector("input[type='password']");
    private final By allButtons = By.cssSelector("button");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitHelper(driver);
    }

    public void open() {
        Log.info("Opening FitForge app: " + TestConfig.BASE_URL);
        driver.get(TestConfig.BASE_URL);
        wait.pageReady();
        wait.visible(By.tagName("body"));
        wait.slowStep();
    }

    public void openLoginScreenFromDefaultAuthPage() {
        wait.visible(By.tagName("body"));

        if (isSignupVisible()) {
            Log.info("Signup screen detected. Clicking existing account sign-in control.");
            clickButtonByText("Sign in");
            waitForLoginScreen();
            wait.slowStep();
            return;
        }

        if (isLoginVisible()) {
            Log.info("Login screen is already visible.");
            wait.slowStep();
            return;
        }

        if (isButtonVisible("Sign up")) {
            Log.info("Auth page state unclear. Opening signup and returning to login.");
            clickButtonByText("Sign up");
            wait.textPresent("Create your account");
            wait.slowStep();
            clickButtonByText("Sign in");
            waitForLoginScreen();
            wait.slowStep();
        }
    }

    public void login(String email, String password) {
        waitForLoginScreen();
        Log.info("Entering login credentials for: " + email);
        wait.visible(emailInput).clear();
        driver.findElement(emailInput).sendKeys(email);
        wait.visible(passwordInput).clear();
        driver.findElement(passwordInput).sendKeys(password);
        wait.slowStep();
        clickButtonByText("Sign In");
        wait.slowStep();
    }

    public void waitForAuthenticationError(String message) {
        wait.textPresent(message);
    }

    public boolean isLoginVisible() {
        return bodyText().contains("Welcome back! Sign in to continue")
                && !driver.findElements(emailInput).isEmpty()
                && !driver.findElements(passwordInput).isEmpty();
    }

    public boolean isSignupVisible() {
        return bodyText().contains("Create your account to get started")
                && bodyText().contains("Already have an account?");
    }

    public void waitForLoginScreen() {
        wait.visible(emailInput);
        wait.visible(passwordInput);
        wait.firstElementWithText(allButtons, "Sign In");
    }

    private void clickButtonByText(String text) {
        wait.firstElementWithText(allButtons, text).click();
    }

    private boolean isButtonVisible(String text) {
        return driver.findElements(allButtons).stream()
                .filter(element -> element.isDisplayed())
                .anyMatch(element -> text.equalsIgnoreCase(element.getText().trim()));
    }

    private String bodyText() {
        return wait.visible(By.tagName("body")).getText();
    }
}
