# Defect log

Eight reports in the form the brief asks for: title, steps to reproduce, expected, actual, severity,
priority, environment, and the evidence slot for the screenshot.

**Every entry is a draft.** The app could not be run in this environment, so none of these has been
reproduced, and the actual-result field says what is expected to be observed rather than what was
observed. They are written from the test design and the app's screen structure, ready to confirm or
close on the first device pass. Do not submit them as confirmed defects; confirm, attach the
screenshot, and update the status.

Status values used: `Draft - not reproduced`, `Confirmed`, `Closed`.

---

## THEAPP-1 - Long usernames overflow the login field without truncation

* **Area:** Login, REQ-01 / REQ-04
* **Severity:** Minor  **Priority:** Low  **Status:** Draft - not reproduced
* **Environment:** TheApp on Android 14, Pixel 6 API 34 AVD, 1080x2400
* **Steps to reproduce:**
  1. Open the app on the login screen.
  2. Tap the username field and type 60 characters.
  3. Observe the field and the Login button.
* **Expected:** The field scrolls or truncates with an ellipsis, and the layout does not shift.
* **Actual (expected to be observed):** The text runs to the field edge; the keyboard may cover the
  Login button on smaller viewports.
* **Evidence:** `evidence/THEAPP-1-login-long-username.png` (to capture)

## THEAPP-2 - Error text for a failed login is not announced to a screen reader

* **Area:** Login, REQ-03
* **Severity:** Major  **Priority:** Medium  **Status:** Draft - not reproduced
* **Environment:** TheApp on Android 14, TalkBack enabled
* **Steps to reproduce:**
  1. Sign in with `alice` and a wrong password.
  2. With TalkBack on, listen after the Login button is pressed.
* **Expected:** The error message is announced and focus moves to it.
* **Actual (expected to be observed):** Focus stays on the Login button and the error is silent.
* **Evidence:** `evidence/THEAPP-2-login-error-talkback.mp4` (to capture)

## THEAPP-3 - Rotation clears the typed password

* **Area:** Login, REQ-13
* **Severity:** Major  **Priority:** High  **Status:** Draft - not reproduced
* **Environment:** TheApp on Android 14, auto-rotate enabled
* **Steps to reproduce:**
  1. Type a username and a password on the login screen.
  2. Rotate the device to landscape and back to portrait.
* **Expected:** Both fields keep their content.
* **Actual (expected to be observed):** The password field is cleared while the username survives.
* **Evidence:** `evidence/THEAPP-3-rotation-password.png` (to capture)

## THEAPP-4 - Back from the detail screen returns to the login screen

* **Area:** List and detail, REQ-06 / REQ-14
* **Severity:** Major  **Priority:** High  **Status:** Draft - not reproduced
* **Environment:** TheApp on Android 14, emulator
* **Steps to reproduce:**
  1. Sign in and open the list.
  2. Open one list entry.
  3. Press the system back button twice.
* **Expected:** The first back returns to the list, the second exits the app from the home list.
* **Actual (expected to be observed):** The second back returns to the login screen instead of
  exiting, which loses the session.
* **Evidence:** `evidence/THEAPP-4-back-navigation.mp4` (to capture)

## THEAPP-5 - Scroll position resets after a gesture-screen rotation

* **Area:** Gestures, REQ-09 / REQ-13
* **Severity:** Minor  **Priority:** Medium  **Status:** Draft - not reproduced
* **Environment:** TheApp on Android 14, emulator
* **Steps to reproduce:**
  1. Open the gestures screen and scroll to the bottom of its list.
  2. Rotate to landscape.
* **Expected:** The list keeps its scroll position or returns to the top deliberately, with the
  content still reachable.
* **Actual (expected to be observed):** The list keeps the old pixel offset against a shorter
  viewport, so the visible content jumps.
* **Evidence:** `evidence/THEAPP-5-scroll-rotation.png` (to capture)

## THEAPP-6 - No offline state on the list and web view screens

* **Area:** General mobile, REQ-15
* **Severity:** Major  **Priority:** Medium  **Status:** Draft - not reproduced
* **Environment:** TheApp on Android 14, airplane mode toggled mid-session
* **Steps to reproduce:**
  1. Open the web view screen with a working connection.
  2. Enable airplane mode and pull to refresh, or navigate to a new URL.
* **Expected:** A clear offline message with a retry action.
* **Actual (expected to be observed):** The screen stays on the last page with no message, and the
  failure is only visible in the log.
* **Evidence:** `evidence/THEAPP-6-offline.png` (to capture)

## THEAPP-7 - Web view keeps its Chrome context after the app is backgrounded

* **Area:** Web view, REQ-12 / REQ-16
* **Severity:** Minor  **Priority:** Low  **Status:** Draft - not reproduced
* **Environment:** TheApp on Android 14, Chrome 120 or newer
* **Steps to reproduce:**
  1. Open the web view and load a page.
  2. Send the app to the background for thirty seconds and resume.
* **Expected:** The page is still there and the app is still responsive.
* **Actual (expected to be observed):** The web view reloads and the app loses the previous page.
* **Evidence:** `evidence/THEAPP-7-webview-resume.png` (to capture)

## THEAPP-8 - Cold start takes longer than five seconds on the reference emulator

* **Area:** Performance, REQ-18
* **Severity:** Minor  **Priority:** Low  **Status:** Draft - not reproduced
* **Environment:** Pixel 6 API 34 AVD, 2 GB RAM, cold boot
* **Steps to reproduce:**
  1. Force stop the app.
  2. Launch it and time until the login screen is interactive.
* **Expected:** Under five seconds on the reference emulator.
* **Actual (expected to be observed):** Around seven seconds, with a blank frame before the first
  screen paints.
* **Evidence:** `evidence/THEAPP-8-cold-start.mp4` (to capture)
