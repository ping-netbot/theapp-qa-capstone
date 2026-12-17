# Testable requirements

Extracted from the TheApp build and the capstone brief. Every test case in
`manual/TestCases_and_TraceabilityMatrix.xlsx` names one of these IDs, and the matrix on its own
sheet maps each ID back to its cases and to the automation test method that covers it.

| ID | Area | Requirement | Testable statement |
| --- | --- | --- | --- |
| REQ-01 | Login | Screen layout and labels | The login screen shows a username field, a password field, a Login button, and both fields are labelled and reachable. |
| REQ-02 | Login | Valid sign-in | Valid demo credentials sign the user in and open the home list. |
| REQ-03 | Login | Invalid sign-in | Wrong credentials produce a visible error and keep the user on the login form. |
| REQ-04 | Login | Input validation | Empty fields, whitespace-only input, very long input and special characters do not crash the app and do not sign the user in. |
| REQ-05 | List | List view loads | The home list shows its demo entries after sign-in. |
| REQ-06 | List | Detail view | Selecting a list entry opens the matching detail screen and back returns to the list. |
| REQ-07 | Echo box | Text round trip | Text typed into the echo box is echoed back on submit, and the screen handles empty and long input. |
| REQ-08 | Gestures | Tap | Tapping the tap area updates the on-screen tap count. |
| REQ-09 | Gestures | Scroll | Scrolling the gesture list reveals the entries below the fold. |
| REQ-10 | Gestures | Slide | Dragging the slider changes its value and the value label follows. |
| REQ-11 | Gestures | Drag and drop | Dragging one element onto the drop target registers the drop. |
| REQ-12 | Web view | Embedded page | The web view loads a page, accepts a navigation and exposes its DOM to interaction. |
| REQ-13 | General | Orientation | Rotating the device keeps the screen usable and does not lose typed input. |
| REQ-14 | General | Back navigation | The system back gesture returns to the previous screen and exits cleanly from the home list. |
| REQ-15 | General | Connectivity loss | Losing the network shows a clear state and the app recovers when the network returns. |
| REQ-16 | General | Background and resume | Sending the app to the background and resuming keeps the session and the current screen. |
| REQ-17 | General | Clipboard | Copy from the echo box and paste into it work through the Android clipboard. |
| REQ-18 | General | Launch performance | A cold start reaches the login screen within five seconds on the reference emulator. |
