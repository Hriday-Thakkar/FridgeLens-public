# Design

**Owns:** how the UI, state, and storage work together to meet the acceptance criteria in [spec.md](./spec.md).
**Does not own:** required behavior (see [spec.md](./spec.md)); tasks and schedule (see [plan.md](./plan.md)).

**Due:** M2 · Update whenever the structure of the app changes.

[Back to INDEX](./INDEX.md)

---

## 1. Architecture Overview

Each screen is a stateless composable that shows a UI state and sends events to a ViewModel. ViewModels expose `StateFlow`s and call repositories and device services. Room is the local source of truth for items; Firestore and Firebase Authentication provide sign-in and cross-device sharing, and a sync layer copies changes between Room and Firestore.

Dependencies point one way: screens know only their ViewModel, ViewModels know only repository interfaces (`ItemRepository`, `HouseholdRepository`, `ActivityRepository`, `InsightsRepository`, `ItemConflictRepository`, `ReminderSettingsRepository`), and repositories know Room and Firestore. No screen reads Room or Firebase directly, and every ViewModel can be unit tested with a fake repository. Pure logic that would be a use case in a larger app (date parsing, the Insights calculation, the conflict rule in `ItemConflict`, reminder text) lives in plain Kotlin objects next to the repository that uses it.

```mermaid
flowchart LR
    UI[Compose screens] -->|user events| VM[ViewModels]
    VM -->|UI state| UI
    VM --> R[Repositories]
    R --> DB[(Room: fridgelens-uid.db, one per account)]
    R --> FS[(Cloud Firestore)]
    R --> AUTH[Firebase Authentication]
    VM --> ML[ML Kit text recognition]
    VM --> CAM[CameraX]
    W[WorkManager expiry check] --> DB
    W --> N[Expiry notifications]
```

## 2. UI

| Screen | Purpose | Acceptance Criteria Supported |
|--------|---------|-------------------------------|
| Welcome | App name, tagline, and buttons to create an account or sign in; shown whenever no one is signed in | — |
| Sign in / Create account | One form in two modes: email and password (plus name when creating), or Continue with Google. Sign in also has Forgot password, which emails a reset link to the typed address and shows "Check your email for a reset link", or an error under the email field when the address is blank or malformed | AC-42 |
| Fridge | Expiration-sorted list grouped Expired, Use soon, This week, Later, with All, Mine, and Shared filters; a + button (and an Add manually button when empty) opens Manual entry; tapping an item opens Item detail, and a change made there is confirmed here with Undo. Tapping a reminder that covers several items opens this tab. While the phone is offline, a banner says how many changes will sync when it reconnects. A spinner shows until Room has answered; with Mine or Shared chosen and nothing matching, a card says so and offers All; an Undo that fails says so | AC-09, AC-10, AC-11, AC-15, AC-19, AC-21, AC-44 |
| Item detail | One item's details with Use one, Mark used and Mark discarded; reached by tapping a Fridge row, or by tapping a reminder about that one item. Use one lowers the quantity and stays open, and the other two go back to the Fridge, which confirms the change. It closes by itself if a roommate finishes the item first. A change that could not be saved shows a message and leaves the item as it was | AC-14, AC-15, AC-19, AC-27, AC-28, AC-44 |
| Edit item | The same form as Confirm item, filled in with an item that is already in the fridge, for changing its name, date, what the date means, location, or quantity; reached from Item detail, and Save returns there. Who can see the item is not editable | AC-16 |
| Conflict dialog | Not a screen: a dialog over whichever screen is open when this phone's saved change to an item would replace a roommate's different change. It names the item and lists both versions (name, date, where it is stored, quantity, status), with the fields that differ in bold, and offers Keep mine, Keep theirs and Decide later; dismissing it counts as Decide later | AC-43 |
| Household | Household name, members, invite code, a button to invite roommates, and the activity feed: who added, used, or discarded which item, newest first, with "You" for the signed-in member. Leave household asks first, then opens Set up your household; a failure (such as no connection) shows under the button and changes nothing | AC-06, AC-13, AC-17, AC-41 |
| Set up your household | Create a household by name or join with a 6-character code | AC-01, AC-02, AC-03, AC-04 |
| Invite roommates | Show the invite code, copy it, share it, and continue to the Fridge | AC-01, AC-05 |
| Scan | Camera preview, photo review, recognized name and date candidates, lighting hints | AC-31 to AC-39 |
| Which date? | Shown when the label has more than one date: pick the one that says when it expires, or none of them | AC-37 |
| Confirm item | Name, date, what the date means, location, quantity, and share-with-household, prefilled from the scan; Save adds the item to Room | AC-33, AC-40 |
| Manual entry | The same form with nothing filled in, for items with no label to scan | AC-38, AC-40 |
| Insights | Items past their date (with a button to the Fridge), this week's "N of M items used up" compared with last week, days since anything was thrown out, a tappable four-week chart, and what is thrown out most with how long it usually lasts and a tip | AC-23 to AC-26, AC-29 |
| Settings | Expiry reminders on or off and how many days ahead (1, 2, or 3), saved on the phone with DataStore; Appearance (System, Light or Dark); signed-in account and Sign out | AC-20, AC-45 |

**Navigation:**

```mermaid
flowchart LR
    W[Welcome] --> SI[Sign in]
    W --> CA[Create account]
    SI <--> CA
    SI -- signed in --> T
    CA -- signed in --> T
    T[Bottom bar: Fridge, Household, Scan, Insights, Settings]
    H[Household] --> I[Invite roommates]
    S[Set up your household] --> I
    I --> F[Fridge]
    T --- H
    T --- F
```

**Wireframes:** Submitted as a separate course deliverable; the image files are not stored in this repository. The app root (`FridgeLensApp`) shows the signed-out flow (`AuthNavHost`) or the tabbed app depending on the signed-in user from `SessionViewModel`, so signing in or out swaps between them without explicit navigation. A signed-in user without a household starts on Set up your household (AC-08); the Set up and Invite screens can also be reached from the Household tab.

### App Icon

| Item | Detail |
|------|--------|
| Concept | A fridge whose lower door is a camera lens: the app's idea of scanning what's in your fridge, in one shape. Door gap, handles and lens are cut out of a single silhouette, so the same shape works as the themed (monochrome) icon. |
| Colors | Background green `#3E7B58` (the wireframes' primary green), foreground off-white `#F6FBF7`. Defined as `ic_launcher_background` / `ic_launcher_foreground` in `res/values/colors.xml`. |
| Source files | `docs/assets/icon/foreground.svg`, `background.svg`, `monochrome.svg` (108 × 108 canvas; artwork inside the 66 dp safe zone) |
| 512 × 512 PNG | `docs/assets/icon/icon.png` |
| Generated resources | Adaptive icon `app/src/main/res/mipmap-anydpi/ic_launcher.xml` and `ic_launcher_round.xml`, using `drawable/ic_launcher_foreground.xml`, `ic_launcher_background.xml`, `ic_launcher_monochrome.xml`; fallback images in `mipmap-mdpi` … `mipmap-xxxhdpi` |

## 3. State

| State Holder (e.g., ViewModel) | UI State It Exposes | Events It Handles |
|--------------------------------|---------------------|-------------------|
| `SessionViewModel` | The signed-in user's uid, or null when signed out, from `AuthRepository` | Firebase sign-in state changes |
| `FridgeViewModel` | `FridgeUiState`: selected filter, items grouped by urgency, count expiring soon, empty flag, loading flag (until Room answers), whether the fridge holds anything at all (so an empty filter is told apart from an empty fridge), and an Undo-failed flag. Reads active items from `ItemRepository` (Room); Mine means added by the signed-in user's uid | Filter chip selected, Undo after Mark used or Mark discarded, Undo failure shown |
| `ItemConflictViewModel` | `ItemConflictUiState`: the first conflicting item not put off (this phone's version and the roommate's), whether a choice is being saved, and whether saving it failed. Reads the conflicts the sync found from `ItemConflictRepository`. Shown by the dialog that `FridgeLensApp` places over every screen | Keep mine, Keep theirs, Decide later (or dismissing the dialog) |
| `SyncStatusViewModel` | How many shared changes are waiting to upload while the phone is offline (0 while online), from the pending count in Room and `ConnectivityMonitor` | Connectivity or pending count changes |
| `ItemDetailViewModel` | `ItemDetailUiState`: the item kept live from `ItemRepository`, loaded, updating and update-failed flags, the outcome handed back to the Fridge, and a gone flag when a roommate finished the item first | Use one, Mark used, Mark discarded |
| `ScanViewModel` | `ScanUiState`: captured photo, capturing and recognizing flags, recognized text, date candidates, lighting hint, flash state, error flags | Photo taken, retake, text recognized, torch toggled |
| `AddItemViewModel` | `AddItemUiState`: name, date candidates, chosen date, date kind, location, quantity, shared, name and date errors, saving, save-failed and saved flags. Shared by Which date?, Confirm item and Manual entry | Started from a scan, from nothing, or from an existing item to edit, date picked or cleared, fields changed, save tapped |
| `AuthViewModel` | `AuthUiState`: sign-in or create-account mode, name, email, password, loading flag, error, and whether a password-reset email was sent | Field changed (clears the reset confirmation), submit tapped, Continue with Google tapped, Forgot password tapped |
| `HouseholdSetupViewModel` | `HouseholdSetupUiState`: household name, entered code, loading flag, error, created household | Name or code changed, create tapped, join tapped, created result consumed |
| `HouseholdViewModel` | `HouseholdUiState`: Loading, None, or Present with the household, its recent activity (from `ActivityRepository`, only events for this household) and the signed-in uid, kept live by `HouseholdRepository` (Room cache first, then Firestore listeners). Shared by the Household tab, the Invite screen and launch routing. Also `LeaveHouseholdUiState`: leaving flag, error (network or other) and a one-shot left flag | Leave household confirmed, left result consumed, error dismissed |
| `InsightsViewModel` | `InsightsUiState`: Loading, Empty with the past-date count, or Ready with the `InsightsSummary` that `InsightsRepository` computes from every item in Room | — |
| `SettingsViewModel` | Reminder settings from `ReminderSettingsRepository` (DataStore) the signed-in account's name and email from `AuthRepository`, and the appearance choice from `AppearanceRepository` | Reminders switched on or off, days ahead chosen, appearance chosen, sign out |

## 4. Storage and Data

**Data model:**

| Entity | Key Fields | Source | Stored In |
|--------|------------|--------|-----------|
| `ItemEntity` (item) | id, name, expiresOn, dateKind, quantity, usedUnits, status, addedByUid, householdId, syncState | Scan result or manual entry | Room `items`; Firestore `households/{id}/items` |
| `HouseholdEntity` | id, name, inviteCode, createdBy | Firestore household document | Room `households` (offline cache); Firestore |
| `MemberEntity` | uid, householdId, displayName | Firestore household document | Room `members` (offline cache); Firestore |
| `ActivityEntity` (activity event) | id, householdId, actorUid, actorName, action, itemId, itemName, createdAt, syncState | Added, used or discarded on a shared item | Room `activity`; Firestore `households/{id}/activity` |
| User | uid, displayName, email, householdId | Firebase Authentication | Firestore `users/{uid}` |

**Local storage:**

The device keeps one Room database per account that signs in on it (`fridgelens-{uid}.db`, schema version 4, exported to `code/app/schemas/`; version 2 added the `activity` table, version 3 added `usedUnits` to items and version 4 added `baseVersion` to items, each with a migration that leaves existing rows as they were); the UI reads from the signed-in account's database and Firestore sync writes into it. Signing out deletes nothing, so private items and changes not uploaded yet are still there when that account signs back in, and another account on the same phone never sees them. Reminder settings are kept per account the same way (DataStore file `reminders-{uid}`). The appearance choice (System, Light or Dark) is the one setting kept for the whole phone, not per account: `AppearanceStore` saves it in SharedPreferences (`appearance`), so the Welcome screen uses it too and `MainActivity` can read it before the first frame. The older shared `fridgelens.db` is deleted on first launch because its rows could belong to anyone. `items` holds one row per inventory item: `id` (UUID string, primary key), `householdId` (null until the user joins a household), `name`, `expiresOn` (epoch day), `dateKind` (`BEST_BY`, `USE_BY`, `SELL_BY`, `UNKNOWN`), `addedByUid`, `addedByName`, `location`, `quantity`, `usedUnits` (units taken off with Use one while the item is still in the fridge), `shared`, `status` (`ACTIVE`, `USED`, `DISCARDED`), `photoPath`, `createdAt` and `updatedAt` (epoch millis), `syncState` (`PENDING` or `SYNCED`), and `baseVersion` (the Firestore `version` the row was last in step with; null for an item never uploaded and for items synced before versions existed). Every local write leaves a row `PENDING` until the sync layer uploads it. `activity` holds one row per change to a shared item: `id` (UUID string, primary key), `householdId` (null until the user joins a household), `actorUid` and `actorName` (who made the change), `action` (`ADDED`, `USED`, `DISCARDED`), `itemId`, `itemName` (the name when it happened), `createdAt` (epoch millis), and `syncState` (`PENDING` or `SYNCED`). `RoomItemRepository` writes an event whenever an item is added, used (including Use one while several units are left) or discarded, so the screens do not have to; private items (`shared` = false) and changes that did nothing leave no event. Undo does not remove an event. The Household tab's feed reads the newest 50 events through `ActivityRepository` (`RoomActivityRepository` over `ActivityDao.observeRecent`), and `ActivityTimeText` turns each timestamp into "Just now", minutes ago, a time today or yesterday, or a date. `households` (`id`, `name`, `inviteCode`, `createdBy`) and `members` (`uid`, `householdId`, `displayName`) cache the current household so the Household tab works offline; deleting a household removes its members.

**Cloud storage (Firestore):**

Room is what the UI reads; Firestore is how roommates share data. Users sign in with Firebase Authentication (email and password, or Google through Credential Manager).

| Path | Fields | Who Can Access |
|------|--------|----------------|
| `users/{uid}` | `displayName`, `email`, `householdId`, `lastSignInAt` | That user only |
| `households/{householdId}` | `name`, `inviteCode`, `createdBy`, `memberUids`, `memberNames` (uid → name), `createdAt` | Read by id only, never listed. A signed-in user can create one with themselves as the only member, and can add or remove only themselves afterwards. The name, invite code and creator never change, and nobody can delete one |
| `households/{householdId}/items/{itemId}` | Same as the Room `items` row, minus `photoPath`, `syncState` and `baseVersion`, plus `version` (a new random string on every upload, used to spot simultaneous edits) | Household members read and write; every item carries its own household id |
| `households/{householdId}/activity/{eventId}` | Same as the Room `activity` row, minus `syncState` | Household members read; a member adds or re-uploads only events with their own `actorUid`; nothing is deleted |
| `inviteCodes/{code}` | `householdId` | A signed-in user can look one up by its code, never list them. It can be created only together with the household its creator is making, and never changed or deleted |

**Simultaneous edits (AC-43).** `ItemSync` uploads an item inside a Firestore transaction that first reads the item's document. `ItemConflict.checkUpload` compares the document's `version` with the row's `baseVersion`: equal means nobody else saved the item since this phone last matched it, so the upload goes ahead with a new `version`, and the row records that version as its base. Different means a roommate saved first. If the two versions say the same thing (name, date, kind, location, quantity, units used, status) the row just takes the roommate's version as its base and becomes `SYNCED`. If they differ, nothing is uploaded: the edit stays `PENDING` in Room and the pair goes to `ItemConflictInbox`, and `ItemConflictViewModel` asks the user. The phone that asks is the one whose upload would replace a roommate's newer save, which is the phone that reconnects second. Keep mine rebases the row onto the roommate's `version`, so the next upload replaces theirs; Keep theirs saves the roommate's version over the row (keeping the photo). Either way the item changes on the other phone through the normal listener, within the 5 seconds of AC-43. Decide later, or dismissing the dialog, loses nothing: the edit is still `PENDING` and the conflict is found again the next time the sync runs. Each item has its own document and version, so edits to different items never ask. The listener never replaces a `PENDING` row, so a roommate's download cannot silently erase an edit that is waiting; uploads wait for `ConnectivityMonitor` to report online, because a transaction cannot queue offline the way a plain write does. Documents and rows from before versions existed have no version; two missing versions count as equal, so they never ask, and the first upload gives the item one.

`ActivitySync` copies events the same way `ItemSync` copies items: events waiting in Room are uploaded under their own id (so a retry never adds a second copy), and the newest 100 events from roommates are downloaded into Room. Items whose `householdId` is null stay in Room only. When the user joins a different household, starting its sync first deletes the shared items and the activity of any other household from Room, so only the new household's data is shown; private items stay. Leaving a household does the same cleanup without a new household: once the Firestore transaction that removes the member succeeds, `HouseholdDao.clearAfterLeaving` deletes the shared items, the activity and the cached household from Room in one transaction; private items and anything made before the user had a household stay. The transaction needs the server, so leaving fails with an error while offline and nothing is removed. Security rules live in [`firestore.rules`](./firestore.rules) and are published from the Firebase console.

**External APIs:**

| API | Purpose | Notes |
|-----|---------|-------|
| Firebase Authentication | Email and Google sign-in | Google sign-in needs each developer's debug SHA-1 in the Firebase console |
| Cloud Firestore | Shared household and item data | Room stays the local source of truth, so the app works offline |

## 5. Tech Stack

Libraries and frameworks the app uses. Development tools, language, and SDK versions are listed in the [README](./README.md#setup).

| Purpose | Technology |
|---------|------------|
| UI | Jetpack Compose with Material 3 |
| Navigation | Navigation Compose |
| State | ViewModel and StateFlow |
| Local storage | Room 2.8 with KSP, schema exported to `code/app/schemas/` |
| Networking | Firebase Authentication and Cloud Firestore (no REST layer) |
| Other SDKs | CameraX, ML Kit Text Recognition, WorkManager, Credential Manager with Google sign-in |

## 6. Design Decisions

Record significant choices so teammates and reviewers understand why the app is built this way.

| Decision | Alternatives Considered | Reason |
|----------|-------------------------|--------|
| Room is the single source of truth for the UI | Reading Firestore directly | Items stay visible offline and a sync layer can retry pending changes later. |
| Six-character invite codes from `ABCDEFGHJKLMNPQRSTUVWXYZ23456789` | Longer random codes, links | Easy to read aloud and type; leaving out 0, O, 1, and I avoids mix-ups. |
| One household per user (`users/{uid}.householdId`) | Several households per user | Matches roommate use and keeps launch routing simple. |
| One local database per account | One shared database wiped on sign-out | Roommates can share a phone without seeing each other's private items, and signing out never loses unsynced or private items. |
| Activity events are written by the repository, not the screens | Each ViewModel recording its own events | Every way of adding, using or discarding an item is covered, and the three screens that change items cannot forget it. |
| Tapping a reminder opens its target through the launch intent | A deep link, or a separate screen | One reminder shows one notification, so the intent carries the item's id (or a flag for the Fridge); `MainActivity` hands it to the UI, which opens the Fridge and then the detail screen so Back lands on the Fridge. It works from a closed app too. |
| Ask the user when an upload would replace a roommate's different save of the same item | Last write wins; merging field by field | A silent overwrite loses a roommate's change without anyone knowing (US-11). Merging by field can build an item neither person chose, and the item has only five fields a person edits, so showing both versions is clearer. A version string on each document, checked in a transaction, finds a clash without comparing phone clocks. |
| Leaving a household needs a connection | Queueing the leave and applying it on reconnect | The other members must stop seeing the leaver, and the leaver's phone must not delete shared items while roommates still list them as a member. A transaction either does both or neither. |
| Joining a different household removes the old household's shared items and activity from the phone | Hiding them with a household filter on every screen | One place does the cleanup (where sync starts for the household), and every screen and Insights read the same data. Whatever of the old household had not uploaded yet is lost. |
| The offline banner reads connectivity from `ConnectivityManager`, not a timer | Showing the pending count after a few seconds | A delay also flashes the banner when the server is slow, and misses the offline case the spec asks for. The monitor reports online only when the system has validated the connection, so the banner also shows on Wi-Fi with no internet. |
| App root switches on Firebase's signed-in user | Navigating to the main app after each sign-in call | Sign-in, sign-up, Google, and sign-out all land in the right place with no navigation code in the forms, and signing out clears the main back stack. |
| Dark mode switches the palette, not the screens | A `CompositionLocal` palette passed to every screen, or separate dark screens | Every color name in `Color.kt` has a light and a dark value and reads `AppPalette.isDark`, a Compose state that `MainActivity` sets from the saved choice and the phone's setting. The roughly 300 places that already use the names did not have to change, and the Material color scheme is built from the same names. Screens must use the names (`Paper`, `OnInk`, `InkDeep`) instead of `Color.White` or `Color.Black`, except over the camera preview. |
| On-device text recognition with ML Kit | Cloud OCR | Scans work offline and need no server round-trip. |
