# TheApp QA capstone - manual QA cycle and Appium automation suite

Sprint 4 capstone (item 15272), end-to-end mobile testing of **TheApp**, the open-source Appium Pro
test application. Two tracks, both delivered: a complete manual QA cycle and a Java Appium suite.

```
theapp-qa-capstone/
├── automation/     Appium 2 + Java (TestNG) suite, one class per scenario, shared BaseTest
├── manual/         Test plan (PDF), test cases + traceability matrix (XLSX), closure summary (PDF)
└── docs/           testable requirements, drafted bug log, evidence checklist
```

## Where to look first

| I want to... | Open |
| --- | --- |
| Read the test plan | [manual/TestPlan.pdf](manual/TestPlan.pdf) |
| Read the test cases and the traceability matrix | [manual/TestCases_and_TraceabilityMatrix.xlsx](manual/TestCases_and_TraceabilityMatrix.xlsx) |
| Read the closure summary | [manual/TestClosureSummary.pdf](manual/TestClosureSummary.pdf) |
| Read the requirement list the cases trace to | [docs/requirements.md](docs/requirements.md) |
| Read the defect reports | [docs/bug-log.md](docs/bug-log.md) |
| Run the automation suite | [automation/README.md](automation/README.md) |
| Know what still has to be captured on a device | [docs/evidence-checklist.md](docs/evidence-checklist.md) |

## What is in the manual track

* **Test plan** - objective, in and out of scope, the six feature areas, the testing types applied,
  entry and exit criteria, environment, risks and deliverables. One page.
* **Test cases** - 36 cases across eight named suites: login GUI, login positive, login negative
  (including boundary values), list and detail, echo box, gestures, web view, and general mobile
  (orientation, back navigation, connectivity, background, clipboard, launch performance). Every case
  has an ID, a title, preconditions, steps, an expected result, an actual result column and a status.
* **Traceability matrix** - on its own sheet, mapping each of the 18 requirements to the test cases
  that cover it and to the automation test method where one exists.
* **Bug log** - eight drafted defect reports with severity, priority, environment, steps to
  reproduce, expected and actual, in `docs/bug-log.md` and on its own sheet in the workbook.
* **Closure summary** - counts, pass rate, bugs found, exit criteria status. One page.

## Status, honestly

The artifacts are complete as documents. **Execution has not happened**: this environment has no
Android SDK, no emulator and no physical device, so every case is marked *Not run* and every defect
report is marked *Draft - not reproduced*. The test cases, expected results and steps are ready to
execute; the actual result and status columns are deliberately empty of invented results.

What that means for submission: the manual track needs one pass on an emulator or a phone to fill
the actual result and status columns and to capture the evidence screenshots, and the automation
track needs one run on the emulator plus one on a physical device. `docs/evidence-checklist.md`
lists each capture, in the order the brief asks for it.

## Test data

TheApp ships demo credentials, `alice` / `mypassword`, documented with the app. They are fixtures of
a test application, not a real account. The suite reads them from `utils/AppActions`.
