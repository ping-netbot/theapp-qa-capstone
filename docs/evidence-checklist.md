# Evidence checklist

The brief asks for screenshots that can only be captured on a machine with Android tooling. This
environment has no Android SDK, no emulator and no device, so nothing on this list was produced
here, and nothing in this repository pretends otherwise. Work through it in order on the machine
that runs the suite, and put the files in `docs/evidence/`.

| # | Capture | Where it comes from | File name |
| --- | --- | --- | --- |
| 1 | Clean `appium-doctor --android` output | terminal after `npm install -g appium` and `appium driver install uiautomator2` | `evidence/appium-doctor.png` |
| 2 | Emulator booted, app installed | Android Studio Device Manager, `adb devices` | `evidence/emulator.png` |
| 3 | Valid login test passing | `mvn test -Dtest=LoginTest#validLoginNavigatesToHome` | `evidence/login-valid.png` |
| 4 | Invalid login test passing | `mvn test -Dtest=LoginTest#invalidLoginShowsError` | `evidence/login-invalid.png` |
| 5 | Empty fields test passing | `mvn test -Dtest=LoginTest#emptyFieldsDoNotSignIn` | `evidence/login-empty.png` |
| 6 | Tap gesture in action | `mvn test -Dtest=GestureTest#tapGestureIsRegistered` | `evidence/gesture-tap.png` |
| 7 | Scroll gesture in action | `mvn test -Dtest=GestureTest#scrollGestureRevealsLastItem` | `evidence/gesture-scroll.png` |
| 8 | Slide gesture in action | `mvn test -Dtest=GestureTest#slideGestureChangesSliderValue` | `evidence/gesture-slide.png` |
| 9 | Drag and drop in action | `mvn test -Dtest=GestureTest#dragAndDropMovesTheElement` | `evidence/gesture-drag-drop.png` |
| 10 | Web view test on Android | `mvn test -Dtest=WebViewTest` | `evidence/webview.png` |
| 11 | Real device connected | `adb devices` showing the UDID | `evidence/real-device.png` |
| 12 | Real-device rerun passing | `mvn test -Dsurefire.suiteXmlFiles=testng-real-device.xml -Dreal.device=true -Ddevice.udid=<UDID>` | `evidence/real-device-run.png` |
| 13 | Manual execution pass | fill Actual Result and Status for all 36 cases in the workbook | `manual/TestCases_and_TraceabilityMatrix.xlsx` |
| 14 | Jira board with the eight defects | Jira, one issue per report in `docs/bug-log.md`, screenshot attached to each | `evidence/jira-board.png` |

Two notes so the run does not stall:

* Chrome must be installed on the emulator for the web view context to appear. If the context list
  shows only `NATIVE_APP`, install Chrome and rerun.
* The real-device run needs the APK installed on the phone and the phone's UDID in the command. The
  suite fails with an explicit message when `-Ddevice.udid` is missing rather than silently running
  on the emulator.
