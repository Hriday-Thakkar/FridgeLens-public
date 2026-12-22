# Testing

**Owns:** how each acceptance criterion is verified, and the latest results.
**Does not own:** the criteria themselves (see [spec.md](../spec.md)) or test commands (see [README](../README.md#checks)).

**Due:** M3 (started) · M4 (complete)

[Back to INDEX](../INDEX.md)

---

## Acceptance Criteria Verification

Refer to criteria by ID; do not restate them here. Every must-have criterion needs at least one entry.

Unit tests use JUnit 4. Instrumented tests use AndroidX Test with JUnit 4 and an in-memory Room database. "Not run" means the check has not been done yet.

**Status (2026-12-05):** 49 of 49 rows pass. AC-43 (conflict dialog, T-46) passes its unit tests and the manual check on an emulator.

**Release build (T-49, 2026-12-05):** `./gradlew assembleRelease` built `app-release.apk` (version 1.0, signed with the debug key) from main at `302aa9e`; on that commit the 228 unit tests and the 22 instrumented tests (`./gradlew connectedDebugAndroidTest`, Pixel 8 Pro, API 36) all pass. The release APK was installed on one emulator and the rows dated 2026-12-05 were run on it. The rows that need two phones, a sign-in or a physical phone (AC-03, AC-08, AC-10 to AC-12, AC-18, AC-19, AC-22, AC-26, AC-33 to AC-37, AC-39, AC-42, QR-02, QR-04) keep their 2026-12-03 result; no code changed between that pass and `302aa9e`. If more code merges before the final tag (T-46), rerun the rows it touches on a fresh release build.

| AC | Method | Test Name or Manual Steps | Last Result | Date |
|----|--------|---------------------------|-------------|------|
| AC-01 | Manual | Household setup: create `Johnson St Apartment`; the invite screen shows the name and a 6-character code; Continue opens the Fridge. | Pass (release build 1.0, emulator) | 2026-12-05 |
| AC-02 | Manual | Create with an empty name, then with spaces: an error shows and nothing is created. | Pass (release build 1.0, emulator) | 2026-12-05 |
| AC-03 | Manual | Create on emulator A and join with its code on B; both Household tabs list both members. | Pass (two emulators) | 2026-12-03 |
| AC-04 | Manual | Join with a short code (inline error), then a 6-character code nobody uses ("That code doesn't match a household"). | Pass (release build 1.0, emulator) | 2026-12-05 |
| AC-05 | Manual | Invite screen: Copy code shows "Copied"; Share opens the share sheet with the text and code. | Pass (release build 1.0, emulator) | 2026-12-05 |
| AC-06 | Manual | Household tab shows the name, members and code; Invite roommates opens the invite screen. | Pass (release build 1.0, emulator) | 2026-12-05 |
| AC-07 | Unit | `InviteCodeTest` (6 characters, allowed alphabet, no look-alike characters). Uniqueness: `createHousehold` retries when the code is taken, and the rules make a code create-only (emulator checks). | Pass: format by unit tests on the final commit; uniqueness by the create-time check and the rules; codes seen on the release build were 6 characters from the allowed set | 2026-12-05 |
| AC-08 | Manual | Sign in with and without a household: the setup screen or the Fridge opens. | Pass (emulator) | 2026-12-03 |
| AC-09 | Unit (instrumented) | `ItemDaoTest`, `RoomItemRepositoryTest`, `ItemMappingTest`, `FridgeViewModelTest`. Manual: save an item, turn on airplane mode, force-stop and reopen: it is still listed. | Pass (release build 1.0, emulator: saved in airplane mode, force-stopped, still listed) | 2026-12-05 |
| AC-10 | Manual | Add an item on emulator A and time it showing on B. | Pass (two emulators, Pixel 10 API 37.1) | 2026-11-20 |
| AC-11 | Manual | Mark an item used on B; it leaves A's Fridge. | Pass (two emulators, Pixel 10 API 37.1) | 2026-11-20 |
| AC-12 | Manual | Airplane mode on A, add an item, turn it off: it shows once on B. | Pass (two emulators, Pixel 10 API 37.1) | 2026-11-20 |
| AC-13 | Manual | Household tab, airplane mode, relaunch: the household is still listed. | Pass (two emulators, Pixel 10 API 37.1). Release build 1.0 (one emulator, 2026-12-05): the Household tab still showed the household in airplane mode after a relaunch | 2026-12-05 |
| AC-14 | Manual | Tap an item: the detail shows name, date and kind, location, quantity, who added it, and whether it is shared. | Pass (release build 1.0, emulator) | 2026-12-05 |
| AC-15 | Manual | Mark used on one item and Mark discarded on another: each leaves the Fridge and the app returns to it. | Pass (release build 1.0, emulator) | 2026-12-05 |
| AC-16 | Unit, unit (instrumented), manual | `AddItemViewModelTest`, `RoomItemRepositoryTest`, `ItemDaoTest`. Manual: Edit name, date, location and quantity and save; the new values show on the detail screen, the Fridge and emulator B within 5 seconds. | Pass (two emulators, Pixel 10 API 37.1). Release build 1.0 (one emulator, 2026-12-05): edits to the name, location and quantity showed on the detail and in the list | 2026-12-05 |
| AC-17 | Unit + Manual | `ActivityMapperTest`, `RoomItemRepositoryTest`, `HouseholdViewModelTest`, `RoomActivityRepositoryTest`, `ActivityTimeTextTest`. Manual: add, use and discard on A; B's Household tab lists each, newest first, within 5 seconds. | Pass (unit; two emulators, rechecked with the published rules). Release build 1.0 (one emulator, 2026-12-05): the feed listed the add, two Use one and the Mark used, newest first | 2026-12-05 |
| AC-18 | Instrumented + Manual | `ExpiryCheckWorkerTest`: an item due tomorrow gets one reminder, a second run posts nothing, nothing due posts nothing. Manual: save an item due tomorrow, run the daily check, and one reminder names it. | Pass (instrumented; manual on a physical phone: one notification, "1 item expires soon", naming the item) | 2026-12-03 |
| AC-19 | Unit + Manual | `ReminderTargetTest`. Manual: tap a one-item reminder and its detail opens (app open and closed); a several-item reminder opens the Fridge. | Unit pass; manual pass (emulator) | 2026-12-03 |
| AC-20 | Instrumented + Unit + Manual | `ExpiryCheckWorkerTest`, `SettingsViewModelTest`, `ReminderSettingsTest`. Manual: reminders off, none arrive; on with 1, 2 and 3 days, an item is reminded that many days ahead. | Pass (instrumented, unit); manual pass (emulator) | 2026-12-03 |
| AC-21 | Unit, unit (instrumented), manual | `SyncStatusViewModelTest`, `ItemDaoTest`. Manual: airplane mode, make changes: "You're offline. N changes will sync when you reconnect." shows the count; it clears on reconnect and never shows online. | Pass (release build 1.0, emulator: "You're offline. 1 change will sync when you reconnect.", cleared on reconnect) | 2026-12-05 |
| AC-22 | Manual | Airplane mode, make the four kinds of change, turn it off without reopening: each reaches B once. | Pass (two emulators, Pixel 10 API 37.1) | 2026-11-20 |
| AC-23 | Unit + Manual | `InsightsCalculatorTest`, `InsightsViewModelTest`. Manual: mark items used and discarded; the Insights numbers change. | Pass (unit on the final commit; release build 1.0, emulator) | 2026-12-05 |
| AC-24 | Unit + Manual | `InsightsCalculatorTest` (top three, names grouped, typical days). Manual: discard one name twice and another once; the order and counts match. | Pass (unit on the final commit; release build 1.0, emulator) | 2026-12-05 |
| AC-25 | Unit + Manual | `InsightsCalculatorTest`. Manual: with an expired item, Insights shows the count and Open Fridge opens the Fridge. | Pass (unit on the final commit; release build 1.0, emulator) | 2026-12-05 |
| AC-26 | Unit + Manual | `InsightsCalculatorTest`, `InsightsViewModelTest`. Manual: on a new account, Insights explains instead of showing zeros. | Pass (unit, manual) | 2026-11-11 |
| AC-27 | Unit, unit (instrumented), manual | `ItemDetailViewModelTest`, `RoomItemRepositoryTest`, `ItemDaoTest`. Manual: Use one on a quantity-3 item: it reads 2, stays listed, and shows the same on a second emulator. | Pass (two emulators, Pixel 10 API 37.1). Release build 1.0 (one emulator, 2026-12-05): Use one took the quantity from 3 to 2 and the item stayed listed | 2026-12-05 |
| AC-28 | Unit, manual | `ItemDetailViewModelTest`. Manual: quantity 2, Use one: the button hides at 1; Mark used closes the screen, shows the confirmation, and the item leaves the Fridge. | Unit pass on the final commit; manual pass (release build 1.0, emulator) | 2026-12-05 |
| AC-29 | Unit, unit (instrumented), manual | `InsightsCalculatorTest`, `ItemMapperTest`, `ItemDaoTest`. Manual: mark a quantity-3 item used: Insights adds 3; Use one once on another: it adds 1. | Unit pass on the final commit; manual pass (release build 1.0, emulator: Use one twice and Mark used at 2 gave 4 used up) | 2026-12-05 |
| AC-30 | Unit (instrumented), manual | `ItemDaoTest` (the old household's data is removed; private items stay). Manual: A with a shared and a private item joins another household: the Fridge and Insights show only the new one; the private item stays. | Manual pass (two emulators). Release build 1.0 (one emulator, 2026-12-05): after switching households the Fridge and Household tab showed only the new household | 2026-12-05 |
| AC-31 | Manual | Fresh install, Scan tab, deny the camera: "Camera access needed" and Allow camera; allow it and the preview shows. | Pass (physical phone). Release build 1.0 (one emulator, 2026-12-05): denying showed "Camera access needed" and Allow camera; with access the preview showed | 2026-12-05 |
| AC-32 | Manual | Take photo: Retake and Use photo show; Retake returns to the live preview. | Pass (physical phone). Release build 1.0 (one emulator, 2026-12-05): Take photo showed Retake and Use photo; Retake returned to the preview | 2026-12-05 |
| AC-33 | Unit, unit (instrumented), manual | `ItemNameGuessTest`, `RecognizedTextTest`, `AddItemViewModelTest`, `MlKitTextRecognizerTest` (instrumented). Manual: offline, scan "Whole Milk" and "BEST BY 11/02/2026": Confirm item has the name and date. | Unit and instrumented pass (Pixel 8 Pro, API 36); manual pass (physical phone) | 2026-12-03 |
| AC-34 | Unit, manual | `DateParserTest` (US, ISO, day-first, month names, month only, no year). Manual: scan labels in three or more formats; the date matches. | Unit pass; manual pass (physical phone) | 2026-12-03 |
| AC-35 | Unit, manual | `DateParserTest` (Best by, Use by, Sell by, keyword on the previous line, bare date). Manual: scan each kind; its name shows on the result and on Confirm item. | Unit pass; manual pass (physical phone) | 2026-12-03 |
| AC-36 | Unit, manual | `DateParserTest` (impossible dates, compact digits, duplicates, OCR noise). Manual: scan a label with a lot number and barcode; only the date is offered. | Unit pass; manual pass (physical phone) | 2026-12-03 |
| AC-37 | Unit, manual | `DateParserTest`, `AddItemViewModelTest`. Manual: scan a label with two dates; Which date? lists both; pick one, or None of these. | Unit pass; manual pass (physical phone) | 2026-12-03 |
| AC-38 | Unit, manual | `RecognizedTextTest`. Manual: a blank surface shows "Couldn't read any text" (Continue off; Retake and Enter manually work); text with no date shows "Couldn't read a date" and Continue opens Confirm item. | Unit pass; manual pass (physical phone). Release build 1.0 (one emulator, 2026-12-05): a blank scene showed "Couldn't read any text"; Retake and Enter manually worked | 2026-12-05 |
| AC-39 | Unit, manual | `LightingCheckTest`, `ScanViewModelTest`. Manual, physical phone: cover the lens, then a glossy label under a lamp; each hint shows; toggle the flash. | Unit pass; manual pass (physical phone) | 2026-12-03 |
| AC-40 | Unit, manual | `AddItemViewModelTest`. Manual: Save with nothing entered (both errors), then with a name and date (item listed); with Share off the detail says "Only you, on this phone" and a second emulator doesn't list it. | Unit pass on the final commit; manual pass (release build 1.0, emulator) | 2026-12-05 |
| AC-41 | Unit, unit (instrumented), manual | `HouseholdViewModelTest`, `ItemDaoTest`. Manual: two emulators in one household, B taps Leave: A's list drops B within 5 seconds; B opens Set up, sees none of the household's items, keeps its private item. Offline: error, no change. | Unit and instrumented pass (Pixel 8 Pro, API 36); manual pass on two emulators (the other member's list dropped the leaver; the private item stayed). Release build 1.0 (one emulator, 2026-12-05): the leaver saw the Leave dialog, then "Set up your household" | 2026-12-05 |
| AC-42 | Unit, manual | `AuthViewModelTest`. Manual: Forgot password with a valid email (message shown, email arrives), a blank and a bad one, and airplane mode. | Unit pass; manual pass (Pixel_10a, API 37; a real account received the reset email) | 2026-12-03 |
| AC-43 | Unit, manual | `ItemConflictTest`, `ItemConflictRepositoryTest`, `ItemConflictViewModelTest`, `ItemMapperTest`. Manual: two emulators, one household. Put both in airplane mode and change the same item differently (for example the quantity on A, the location on B), then turn airplane mode off on A and then on B: B shows a dialog with both versions and Keep mine and Keep theirs. Keep mine: A shows B's change within 5 seconds. Repeat and choose Keep theirs: B shows A's version and A is unchanged. Change two different items offline: no dialog on either phone. Tap Decide later: the dialog closes, the edit is still listed as waiting, and it asks again after reopening the app. | Unit pass; manual pass (emulator) | 2026-12-05 |
| AC-44 | Unit, manual | `FridgeViewModelTest`, `AddItemViewModelTest`, `ItemDetailViewModelTest`, `AuthValidationTest`, `HouseholdSetupViewModelTest`, `ScanViewModelTest`. Manual: Mine and Shared with no matches show the card and Show all items; failed sign-in, household create and scan each show a message. A failed save can't be forced by hand. | Unit pass on the final commit; manual pass (release build 1.0, emulator: the Shared filter card and Show all items) | 2026-12-05 |
| AC-45 | Unit, manual | `AppearanceTest`, `SettingsViewModelTest`. Manual: Settings: Dark, Light and System on every screen; reopen; sign out and check Welcome and sign-in. | Unit pass on the final commit; manual pass (release build 1.0, Pixel 8 Pro, API 36): Light and Dark switch straight away and survive a relaunch | 2026-12-05 |

## Quality Requirements Verification

| QR | How It Was Checked | Last Result | Date |
|----|--------------------|-------------|------|
| QR-01 | The AC-09 steps with airplane mode on (viewing and saving items only). | Pass (release build 1.0, emulator, airplane mode: viewing and saving items) | 2026-12-05 |
| QR-02 | Stopwatch: a change on one emulator shows on another. | Pass (two emulators, Pixel 10 API 37.1) | 2026-11-20 |
| QR-03 | Search the source for hard-coded text; run `./gradlew lintDebug`. | Pass. Lint 0 errors, 38 warnings (31 version notices left alone, 3 real plural warnings fixed). One hard-coded case found (the reminder words), moved to `strings.xml` with a test. Rerun on the final commit: 0 errors, 38 warnings | 2026-12-05 |
| QR-04 | 50 checks of `firestore.rules` on the Firebase emulator. Manual, after publishing: a second account outside the household can't read items or change members. | Pass: 50 emulator checks; after publishing, a second account outside the household was refused | 2026-12-03 |

## Devices and Configurations Tested

- Pixel_10a emulator, API 37, Google APIs with Play Store image (unit tests, the Room DAO test, and the T-04 manual checks).
- Pixel 8 Pro emulator, API 36 (the instrumented tests for T-37).
- Pixel_10a emulator, API 37: the whole instrumented suite, `./gradlew connectedDebugAndroidTest`, 22 tests, all pass (T-44, 2026-12-01).
- Two Pixel 10 emulators, API 37.1, signed in as two accounts in one household (T-21: AC-10 to AC-13, AC-16, AC-17, AC-21, AC-22, AC-27, QR-02).
- Two emulators, two accounts: the household, item, reminder and failure checks (2026-12-03).
- A physical phone with real food labels: scanning, the lighting hints and the reminder (T-45, 2026-12-03).
- Other screen sizes and large text, on every screen after the UI restyle (T-39, T-40).
- Pixel 8 Pro emulator, API 36: the release build (`app-release.apk`, version 1.0) for the final regression, and the instrumented suite on the final commit (T-49, 2026-12-05).

## Known Issues

- Items synced before versions existed never show the conflict dialog (AC-43), because two missing versions count as equal. Their first upload gives them a version.
