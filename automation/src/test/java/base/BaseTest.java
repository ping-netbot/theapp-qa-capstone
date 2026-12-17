package base;

import io.appium.java_client.android.AndroidDriver;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.CapabilitiesHelper;

/**
 * Shared driver setup and teardown. Every test class extends this class, so no test class repeats
 * initialisation code (requirement B1 and the non-functional requirement about BaseTest).
 */
public class BaseTest {

    /** The Appium server started with `appium` on the default port. Override with -Dappium.url=... */
    private static final String APPIUM_SERVER_URL =
            System.getProperty("appium.url", "http://127.0.0.1:4723");

    /** Visible to subclasses so page actions can be written directly against the driver. */
    protected AndroidDriver driver;

    /**
     * True when the suite is pointed at a physical device. The real-device test class overrides
     * this method, and the same test bodies then run against the phone instead of the emulator.
     */
    protected boolean useRealDevice() {
        return Boolean.parseBoolean(System.getProperty("real.device", "false"));
    }

    @BeforeMethod(alwaysRun = true)
    public void startSession() throws MalformedURLException {
        AndroidDriver session = new AndroidDriver(
                new URL(APPIUM_SERVER_URL),
                useRealDevice() ? CapabilitiesHelper.realDevice() : CapabilitiesHelper.emulator());
        // A short implicit wait covers the app's own animations; explicit waits are used for
        // anything that depends on a network call, such as the web view.
        session.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        this.driver = session;
    }

    @AfterMethod(alwaysRun = true)
    public void endSession() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
