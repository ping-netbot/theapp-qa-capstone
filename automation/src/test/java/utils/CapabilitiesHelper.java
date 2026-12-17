package utils;

import io.appium.java_client.android.options.UiAutomator2Options;
import java.io.File;
import java.time.Duration;

/**
 * Builds the desired capabilities for TheApp (Appium Pro test application).
 *
 * <p>Two targets are supported: the AVD emulator that the main suite runs on, and a physical
 * Android device used for the rerun required by task B4. Every capability below is commented with
 * the reason it is set, because a wrong capability is the most common cause of a suite that will
 * not start.</p>
 */
public final class CapabilitiesHelper {

    /** APK downloaded from https://github.com/appium-pro/TheApp/releases and placed in automation/apps/. */
    private static final String APK_PATH =
            System.getProperty("apk.path", System.getProperty("user.dir") + "/apps/TheApp.apk");

    /** Package name of TheApp, as reported by `adb shell pm list packages | grep the_app`. */
    private static final String APP_PACKAGE = "io.cloudgrey.the_app";

    /** Launcher activity of TheApp, as reported by Appium Inspector on first launch. */
    private static final String APP_ACTIVITY = "io.cloudgrey.the_app.MainActivity";

    private CapabilitiesHelper() {
        // Utility class.
    }

    /** Capabilities for the AVD emulator used by the main suite. */
    public static UiAutomator2Options emulator() {
        return base()
                // Name of an AVD that already exists in Android Studio's Device Manager.
                .setDeviceName(System.getProperty("avd.name", "Pixel_6_API_34"));
    }

    /** Capabilities for the physical device used by the B4 rerun. */
    public static UiAutomator2Options realDevice() {
        String udid = System.getProperty("device.udid", "");
        if (udid.isBlank()) {
            throw new IllegalStateException(
                    "Pass the device UDID: mvn test -Dreal.device=true -Ddevice.udid=<UDID> "
                            + "(find it with `adb devices`).");
        }
        return base()
                // The UDID pins the session to that exact device when more than one is attached.
                .setUdid(udid)
                .setDeviceName(udid);
    }

    private static UiAutomator2Options base() {
        UiAutomator2Options options = new UiAutomator2Options();
        // UiAutomator2 is the current Android automation engine; the older UiAutomator1 is retired.
        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        // Installing the APK on every run keeps the device in a known state for the suite.
        options.setApp(new File(APK_PATH).getAbsolutePath());
        // Package and activity let Appium relaunch the app without reinstalling when it is already there.
        options.setAppPackage(APP_PACKAGE);
        options.setAppActivity(APP_ACTIVITY);
        // The splash screen means the first activity is not always the launcher activity.
        options.setAppWaitActivity("*");
        // noReset keeps the app data between tests in a class; the login state is reset by the app itself
        // on logout, and every test starts from a fresh session through BaseTest.
        options.setNoReset(false);
        // newCommandTimeout closes a session that has been idle for two minutes instead of hanging the run.
        options.setNewCommandTimeout(Duration.ofSeconds(120));
        return options;
    }
}
