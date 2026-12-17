# TheApp QA automation suite

Appium 2 + Java (TestNG) suite for **TheApp**, the Appium Pro test application
(`https://github.com/appium-pro/TheApp/releases`). It covers the four areas the brief asks for:
login (valid, invalid, empty), the four gestures, the web view, and a rerun of the login and one
gesture test on a physical device.

## What is in here

```
automation/
├── pom.xml                        Maven project: Appium Java Client, Selenium, TestNG
├── testng.xml                     emulator suite
├── testng-real-device.xml         physical-device suite
└── src/test/java/
    ├── base/BaseTest.java         one driver session per test, teardown, device switch
    ├── tests/LoginTest.java       B2: valid, invalid, empty fields
    ├── tests/GestureTest.java     B3: tap, scroll, slide, drag and drop
    ├── tests/WebViewTest.java     B4: context switch, navigate, interact
    ├── tests/RealDeviceTest.java  B4: login and tap on a physical device
    └── utils/
        ├── CapabilitiesHelper.java  desired capabilities, commented line by line
        └── AppActions.java          sign in and open a demo, shared by the test classes
```

## Setup

1. JDK 17 and Maven 3.9 or newer.
2. Node 18 or newer, then Appium 2 and the Android driver:
   ```
   npm install -g appium
   appium driver install uiautomator2
   appium-doctor --android          # keep this output, it is a required screenshot
   ```
3. Android Studio with an AVD created in Device Manager. The default name in
   `CapabilitiesHelper` is `Pixel_6_API_34`; override it with `-Davd.name=...`.
4. Download the latest APK from the releases page and save it as `automation/apps/TheApp.apk`.
   The `apps/` folder is ignored by git, so the APK is never committed.
5. Start the server: `appium` (default port 4723).

## Run

```
cd automation
mvn test                                                     # every class, emulator
mvn test -Dtest=LoginTest                                    # one class
mvn test -Dtest=LoginTest#validLoginNavigatesToHome          # one method
mvn test -Dsurefire.suiteXmlFiles=testng.xml                 # the emulator suite file
mvn test -Dsurefire.suiteXmlFiles=testng-real-device.xml \
         -Dreal.device=true -Ddevice.udid=<UDID>             # the real-device rerun
```

`-Dtest` and `-Dsurefire.suiteXmlFiles` do not combine: a suite file takes over the selection, which
is why the pom does not pin a suite by default.

`<UDID>` comes from `adb devices`. The real-device run needs USB debugging enabled and the device
authorised on the machine.

## Design notes

* One driver session per test method (`@BeforeMethod` / `@AfterMethod` in `BaseTest`). That costs a
  few seconds per test but removes the ordering problems that a shared session creates.
* Gestures use the W3C Actions API (`PointerInput` + `Sequence`) because `TouchAction` is deprecated
  in the current Appium client. The helper moves the finger in twelve steps; a single jump is read as
  a fling by the app and the drop target is never hit.
* Locators are accessibility ids wherever the app provides them, with one XPath for the login button
  and one for the error text. They were read from Appium Inspector and each one is commented.
* No test writes to the app's stored data. `noReset` is false, so every session installs and starts
  from a clean state.

## Status, honestly

The code is written against the current Appium 2 client and the app's public screen structure, but
**it has not been executed**. This environment has no Android SDK, no emulator and no physical
device, so no run, no appium-doctor output and no screenshots could be produced here. The screenshots
the brief asks for (appium-doctor, each login test, each gesture, the web view on Android, and the
real-device run) are the remaining step, and `../docs/evidence-checklist.md` lists exactly what to
capture. Nothing in this repository claims a passing run.
