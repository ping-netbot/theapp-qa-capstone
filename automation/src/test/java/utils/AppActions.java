package utils;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Actions shared by more than one test class: signing in and opening a demo from the home list.
 *
 * <p>The locators below were read from Appium Inspector against TheApp on the emulator. TheApp
 * exposes accessibility ids for its fields and its demo list, which is why accessibilityId is the
 * preferred strategy here: it does not depend on the view hierarchy and survives layout changes.</p>
 */
public final class AppActions {

    /** Demo credentials documented for TheApp; they are a fixture of the app, not a real account. */
    public static final String VALID_USER = "alice";
    public static final String VALID_PASSWORD = "mypassword";

    private static final By USERNAME_FIELD = AppiumBy.accessibilityId("username");
    private static final By PASSWORD_FIELD = AppiumBy.accessibilityId("password");
    private static final By LOGIN_BUTTON = AppiumBy.xpath("//android.widget.Button[@text='Login']");

    private AppActions() {
        // Utility class.
    }

    /** Signs in with the given credentials and leaves the app on the home list. */
    public static void signIn(AndroidDriver driver, String user, String password) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        WebElement username = wait.until(ExpectedConditions.elementToBeClickable(USERNAME_FIELD));
        username.clear();
        username.sendKeys(user);
        WebElement passwordField = driver.findElement(PASSWORD_FIELD);
        passwordField.clear();
        passwordField.sendKeys(password);
        driver.findElement(LOGIN_BUTTON).click();
    }

    /** Opens one of the demos on the home list by its accessibility id. */
    public static void openDemo(AndroidDriver driver, String demoAccessibilityId) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId(demoAccessibilityId)))
                .click();
    }

    /** True when the login form is still on screen, used by the negative login tests. */
    public static boolean isLoginFormVisible(AndroidDriver driver) {
        return !driver.findElements(USERNAME_FIELD).isEmpty()
                && driver.findElement(USERNAME_FIELD).isDisplayed();
    }
}
