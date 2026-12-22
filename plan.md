# Plan

**Owns:** the current task and what comes next.
**Does not own:** required behavior (see [spec.md](./spec.md)); how the app is built (see [design.md](./design.md)).

**Only this file activates work.** A task may be started, by a teammate or an AI assistant, only when it appears under **Active Tasks**.

**Due:** M1 · Update whenever a task starts, finishes, or is blocked.

[Back to INDEX](./INDEX.md)

---

## Current Milestone

**M4**, due **2026-12-04** · Coordinator and Product Owner: see [docs/ROLES.md](./docs/ROLES.md)

**Goal:** Every screen says what is going on when it is empty, loading or failing; a member can reset a forgotten password and leave a household; the Firestore security rules are fixed, published and tested; the restyled UI is merged and works with large text and on other screen sizes; scanning has written criteria; and every acceptance criterion has a recorded result, on a physical phone as well as emulators. The conflict dialog, the final demo and the release build are in the Final milestone.

## Active Tasks

Keep this list short. Each team member should have no more than two active tasks.

| ID | Task | Implements | Owner | Issue / Branch |
|----|------|------------|-------|----------------|

## Next

| ID | Task | Implements | Owner |
|----|------|------------|-------|

Issues: T-35 #19, T-36 #20, T-37 #21, T-38 #22, T-39 #23, T-40 #24, T-41 #25, T-42 #26, T-43 #27, T-44 #28, T-45 #29, T-47 #30, T-46 #31, T-48 #32, T-49 #33. Each task is worth a similar amount of work per person (about 10 points each, counting a small task as 1, a medium one as 2, a large one as 3).

## Blocked

| ID | Blocked By | What Is Needed, From Whom |
|----|------------|---------------------------|
| None | — | — |

## Milestones

Align these with the project deadlines on Canvas.

| Milestone | Due | Goal | Acceptance Criteria Targeted | Status |
|-----------|-----|------|------------------------------|--------|
| M1 | 2026-10-23 | Project set up; navigation, Fridge list, and camera capture with sample data; household and Room schema drafts | — | [x] |
| M2 | 2026-11-06 | Text recognition and date parsing; confirm, which-date, and manual-entry screens; household create and join in Firestore; item records in Firestore | AC-01 to AC-13 | [x] |
| M3 | 2026-11-20 | Item detail and used or discarded; activity feed; local notifications; live Firestore listeners; offline queue; weekly Insights dashboard (moved from M4) | AC-14 to AC-26 | [x] |
| M4 | 2026-12-04 | Empty, loading and error states; forgot password; leave household; security rules fixed and published; UI restyle merged; accessibility and screen sizes; scan criteria written; testing complete on emulators and a physical phone | AC-01 to AC-42 and AC-44; QR-01 to QR-04 | [x] |
| Final | 2026-12-07 (code freeze) · 2026-12-10 (poster and demo video) | Polished app: conflict dialog, final demo and presentation, release build and final regression | All must-have and should-have, including AC-43; QR-01 to QR-04 | [x] |

## Done

Move tasks here when they are merged. Record AI assistance for each task as required by the CS407 Use of Generative AI Policy; cite AI-assisted code in the code itself using the policy's required format.

| ID | Task | Completed | Merge Request | AI Assistance |
|----|------|-----------|---------------|---------------|
| T-01 | Create the Android project in `code/` | 2026-10-23 | !1 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-02 | Bottom navigation bar and placeholder screens | 2026-10-24 | !2 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-05 | Inventory (Fridge) list screen with sample data | 2026-10-24 | !3 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-06 | Camera capture on the Scan screen | 2026-10-24 | !4 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-09 | ML Kit Text Recognition on the captured photo | 2026-10-24 | !5 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-10 | Date parser for label dates | 2026-10-24 | !6 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-04 | Create or join household and invite roommates screens (UI only) | 2026-10-27 | !10 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-08 | Room database schema draft for inventory items | 2026-10-27 | !9 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-15 | Local notifications for items that expire soon | 2026-10-27 | !8 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-16 | Scan problem handling: flash toggle, low-light and glare hints, no-date state | 2026-10-27 | !12 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-07 | Firebase project, Authentication (Google and email), basic Firestore structure | 2026-10-27 | !16 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-17 | App icon: adaptive launcher icon and 512 × 512 PNG | 2026-10-27 | !13 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-18 | Fill in the project documents: spec, testing, README, design, roles, milestones | 2026-10-28 | !17 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-03 | Welcome and sign-in screens (UI only) | 2026-11-06 | !19 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-14 | Room stores the local inventory; Fridge list reads from Room | 2026-11-08 | !23 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-11 | Confirm item, Which date?, and Manual entry screens | 2026-11-08 | !25 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-12 | Household invite code and join flow in Firestore | 2026-11-08 | !20 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-13 | Save item records to Firestore and load them into the Fridge list | 2026-11-08 | !21 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-19 | Reminders read the real inventory | 2026-11-11 | !30 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-28 | Reminder settings on the Settings tab | 2026-11-11 | !31 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-30 | Bug fix: keep each account's data on the phone separate | 2026-11-11 | !32 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-22 | M3 spec, plan and testing update | 2026-11-10 | !29 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-31 | Insights tab: weekly dashboard of food used and thrown out (moved from M4) | 2026-11-11 | !33 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-23 | Item detail screen with Mark used and Mark discarded | 2026-11-13 | !34 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-26 | Record activity events when items change | 2026-11-19 | !37 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-29 | Tapping a reminder opens the item | 2026-11-19 | !38 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-32 | Use one button on the item detail screen for items with a quantity above one | 2026-11-19 | !35 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-27 | Activity feed on the Household tab | 2026-11-20 | !40 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-25 | Offline queue: retry on reconnect and a waiting-to-sync message | 2026-11-20 | !41 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-24 | Edit an item from the detail screen | 2026-11-20 | !42 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-33 | Review follow-ups for Use one: hide it at one unit left, and Insights counts units | 2026-11-20 | !39 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-21 | Two-emulator sync and offline test | 2026-11-20 | !45 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-34 | Clear the old household's items and activity from the phone when joining a different household | 2026-11-20 | !44 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-35 | Fix and publish the Firestore security rules | 2026-12-03 | !58 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-42 | Test pass: sign-in and household | 2026-12-03 | !58 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-45 | Test pass: scanning on real labels and a physical device (after T-41) | 2026-12-03 | !58 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-47 | Docs close-out for M4 | 2026-12-03 | !58 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-39 | Merge the UI restyle (!48) and check every screen | 2026-12-03 | !48 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-40 | Accessibility and screen-size pass | 2026-12-03 | !58 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-43 | Test pass: items, reminders and units | 2026-12-03 | !58 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-36 | Empty, loading and error states on every screen | 2026-12-01 | !51 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-37 | Leave a household from the Household tab | 2026-12-01 | !50 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-38 | Forgot password on the sign-in screen | 2026-12-01 | !56 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-41 | Write the scan, date parsing and confirm criteria | 2026-12-01 | !52 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-44 | Android Lint and hard-coded text check | 2026-12-01 | !57 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-50 | Dark mode with a System, Light or Dark choice in Settings | 2026-12-01 | !53 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-49 | Release build and final regression (Final) | 2026-12-05 | !54, !59 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-46 | Conflict dialog for simultaneous edits (Final) | 2026-12-05 | !60 | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
| T-48 | Final demo: script, demo data and slides (Final) | 2026-12-06 | — (issue #32) | Gemini: brainstorming ideas; syntax; discussing the design to make it better; thinking of error cases; writing some unit tests; making code more efficient in some places by removing redundancy |
