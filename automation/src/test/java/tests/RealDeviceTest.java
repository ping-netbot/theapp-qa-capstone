package tests;

import static org.testng.Assert.assertTrue;

import base.BaseTest;
import io.appium.java_client.AppiumBy;
import java.time.Duration;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import utils.AppActions;

/**
 * B4 real-device rerun: the login test and one gesture test, run against a physical Android device.
 *
 * <p>The only difference from the emulator run is the capabilities: this class overrides
 * useRealDevice(), so BaseTest asks CapabilitiesHelper for the device configuration with the UDID
 * passed on the command line. The test bodies are the same assertions as the emulator suite, which
 * is what makes the two runs comparable.</p>
 */
public class RealDeviceTest extends BaseTest {

    @Override
    protected boolean useRealDevice() {
        return true;
    }

    @Test(description = "B4.2 - valid login on a physical device")
    public void validLoginOnRealDevice() {
        AppActions.signIn(driver, AppActions.VALID_USER, AppActions.VALID_PASSWORD);

        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("listDemo")));
        assertTrue(driver.findElement(AppiumBy.accessibilityId("listDemo")).isDisplayed(),
                "The home list should appear on the physical device too");
    }

    @Test(description = "B4.3 - tap gesture on a physical device")
    public void tapGestureOnRealDevice() {
        AppActions.signIn(driver, AppActions.VALID_USER, AppActions.VALID_PASSWORD);
        AppActions.openDemo(driver, "gesturesDemo");

        driver.findElement(AppiumBy.accessibilityId("tapArea")).click();
        assertTrue(driver.findElement(AppiumBy.accessibilityId("tapArea")).isDisplayed(),
                "The gestures screen should still respond to a tap on the physical device");
    }
}
