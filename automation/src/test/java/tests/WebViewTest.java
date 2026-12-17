package tests;

import static org.testng.Assert.assertTrue;

import base.BaseTest;
import java.time.Duration;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import utils.AppActions;

/**
 * Web view test for B4. TheApp embeds a Chrome-backed web view. Appium sees it as a second context,
 * so the test switches context, navigates, and interacts with a real web element.
 *
 * <p>Chrome must be installed on the device and the webview must be debuggable, which TheApp's
 * debug build is. On a device without Chrome the context list contains only NATIVE_APP and this
 * test fails with a clear message.</p>
 */
public class WebViewTest extends BaseTest {

    @Test(description = "B4.1 - switch to the web view, navigate and interact with a web element")
    public void webViewNavigatesAndFindsElement() {
        AppActions.signIn(driver, AppActions.VALID_USER, AppActions.VALID_PASSWORD);
        AppActions.openDemo(driver, "webviewDemo");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        // The webview takes a moment to attach, so wait for a non-native context to appear.
        wait.until(d -> d.getContextHandles().stream().anyMatch(handle -> handle.contains("WEBVIEW")));

        Set<String> contexts = driver.getContextHandles();
        String webViewContext = contexts.stream()
                .filter(handle -> handle.contains("WEBVIEW"))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("No web view context was exposed: " + contexts));
        driver.context(webViewContext);

        driver.get("https://appiumpro.com");
        WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h1")));

        assertTrue(heading.isDisplayed(), "A heading should be visible in the loaded page");
        assertTrue(heading.getText().toLowerCase().contains("appium"),
                "The page should be the Appium Pro site, got: " + heading.getText());

        // Return to the app so the next test starts in the native context.
        driver.context("NATIVE_APP");
    }
}
