package tests;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import base.BaseTest;
import io.appium.java_client.AppiumBy;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import utils.AppActions;

/**
 * Login tests for B2: a valid login, an invalid login and an empty-form submission.
 * Each scenario is its own @Test method, and each assertion states what the user should see.
 */
public class LoginTest extends BaseTest {

    private static final By HOME_LIST = AppiumBy.accessibilityId("listDemo");

    @Test(description = "B2.1 - valid credentials navigate to the home list")
    public void validLoginNavigatesToHome() {
        AppActions.signIn(driver, AppActions.VALID_USER, AppActions.VALID_PASSWORD);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOfElementLocated(HOME_LIST));

        assertTrue(driver.findElement(HOME_LIST).isDisplayed(),
                "After a valid login the home list should be visible");
    }

    @Test(description = "B2.2 - wrong credentials show an error and stay on the login form")
    public void invalidLoginShowsError() {
        AppActions.signIn(driver, AppActions.VALID_USER, "wrong-password");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        // The app reports the failure in a text node that contains the word invalid or incorrect.
        // Matching either word keeps the assertion stable across the two builds of TheApp.
        By errorMessage = By.xpath(
                "//*[contains(@text,'Invalid') or contains(@text,'incorrect') or contains(@text,'failed')]");
        wait.until(ExpectedConditions.presenceOfElementLocated(errorMessage));

        assertTrue(driver.findElement(errorMessage).isDisplayed(),
                "An error message should be shown for wrong credentials");
        assertTrue(AppActions.isLoginFormVisible(driver),
                "A failed login must not navigate away from the login form");
    }

    @Test(description = "B2.3 - submitting the empty form does not sign in")
    public void emptyFieldsDoNotSignIn() {
        // No text is typed: the form is submitted exactly as the user finds it.
        driver.findElement(By.xpath("//android.widget.Button[@text='Login']")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("username")));

        assertTrue(AppActions.isLoginFormVisible(driver),
                "The login form should still be displayed after an empty submit");
        assertEquals(driver.findElements(HOME_LIST).size(), 0,
                "The home list must not appear when the form was submitted empty");
    }
}
