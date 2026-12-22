# Specification

**Owns:** what the app should do and what counts as success.
**Does not own:** technologies, storage, or class names (see [design.md](./design.md)); tasks and schedule (see [plan.md](./plan.md)).

**Due:** M1 (initial draft of all sections) · M2 (complete) · M3 (criteria for the M3 features) · Update whenever required behavior changes, *before* changing the code.

[Back to INDEX](./INDEX.md)

---

## 1. Project Idea

**Problem:** People who share a kitchen, mostly roommates in college apartments and dorms, forget what is in the fridge and when it expires. Nobody knows who owns an item or whether someone already used it, so food is thrown away and duplicates get bought. Confusion over printed date labels makes it worse.

**Solution:** FridgeLens is an Android app that turns a quick camera scan of a food label into an expiration plan. On-device text recognition reads the item name and date, the user confirms or corrects it, and the item joins an expiration-sorted inventory. The app reminds the user before the date, records whether the item was used or discarded, and keeps one shared fridge in sync across a household. It relies on the camera, notifications, and offline use (the inventory is stored on the device and syncs when the network returns).

**In scope:**
- Camera scan of a food label with on-device text recognition and date parsing, plus a confirm and manual-entry path.
- An expiration-sorted inventory with used and discarded states.
- Local reminders before an item expires.
- A shared household: one person creates it, roommates join with a 6-character invite code, and everyone sees the same fridge.
- Item changes on one phone appear on the other members' phones.
- Use without a network connection, with local changes synced later.
- A weekly waste-and-savings dashboard.

**Out of scope:**
- Deciding whether food is safe to eat. The app organizes dates and reminders only.
- iOS or web versions.
- Recipe suggestions and grocery lists.

## 2. Users

**Target users:** Roommates in UW–Madison apartments and dorms who share limited fridge space, buy similar products, and shop on different schedules. Budget-conscious families who want to cut duplicate purchases are a secondary group.

| ID | User Story | Priority |
|----|------------|----------|
| US-01 | As a roommate, I want to create a household and get an invite code so that my roommates can join our shared fridge. | Must have |
| US-02 | As a roommate, I want to join an existing household with a code so that I see the fridge we all share. | Must have |
| US-03 | As a roommate, I want items that others add or change to appear on my phone so that I know what is still in the fridge. | Must have |
| US-04 | As a roommate, I want to keep using the app without a connection so that my items are never lost when the signal is weak. | Must have |
| US-05 | As a household member, I want to see who is in my household and re-share the invite code later so that I can bring in someone who joins after we start. | Should have |
| US-06 | As a household member, I want to open an item, see its details, and mark it used or discarded or fix a mistake so that the fridge list stays accurate. | Must have |
| US-07 | As a roommate, I want to see who added, used, or discarded what so that I know what happened to the food without asking. | Should have |
| US-08 | As a household member, I want a reminder before an item expires, based on what is really in the fridge, so that I use it in time. | Must have |
| US-09 | As a roommate, I want to see each week how much of our food was used and how much was thrown out so that we can waste less. | Should have |
| US-10 | As a roommate, I want to use one unit of an item that has several so that the count stays right without marking the whole item used. | Should have |
| US-11 | As a roommate, I want to choose which version to keep when two of us change the same item so that nobody's change is lost without my knowing. | Should have |
| US-12 | As a roommate, I want to scan a food label and have its name and date read for me so that adding an item takes a few seconds. | Must have |
| US-13 | As a roommate, I want to add an item by hand, or correct what the scan read, so that I can track food whose label cannot be read. | Must have |
| US-14 | As a roommate, I want a dark look for the app so that it is comfortable to use at night. | Should have |

## 3. Acceptance Criteria

Write success before code. Each criterion describes **observable behavior** that someone could check without reading the code. Avoid vague goals such as "make it work" or "should be fast."

| ID | Behavior | Observable Result | User Story | Priority |
|----|----------|-------------------|------------|----------|
| AC-01 | Create a household | Entering the name "Johnson St Apartment" and tapping Create opens the invite screen showing that name and a 6-character code. | US-01 | Must have |
| AC-02 | Reject a blank household name | Tapping Create with an empty or whitespace-only name shows an error under the name field; no household is created and the screen stays open. | US-01 | Must have |
| AC-03 | Join with a valid code | Entering the code shown on phone A into phone B and tapping Join opens the invite screen, and the Household tab on both phones lists both members. | US-02 | Must have |
| AC-04 | Reject a wrong code | A code shorter than 6 characters shows an error without contacting the server. A 6-character code that no household uses shows "That code doesn't match a household," and the user is not added to any household. | US-02 | Must have |
| AC-05 | Share the invite code | Copy code puts the code on the clipboard and shows a "Copied" message. Share opens the system share sheet with the text "Join my FridgeLens fridge with code" followed by the code. | US-01, US-05 | Must have |
| AC-06 | Show the household | The Household tab shows the household name, its members, and its invite code. Invite roommates opens the invite screen. | US-05 | Should have |
| AC-07 | Issue unambiguous, unique codes | Every invite code is 6 characters from A–Z and 2–9 with no 0, O, 1, or I, and no two households ever hold the same code. | US-01 | Must have |
| AC-08 | Route by household at launch | A signed-in user with no household lands on "Set up your household." A signed-in user with a household lands on the Fridge tab. | US-01, US-02 | Must have |
| AC-09 | Keep items on the device | An item saved with airplane mode on is still in the Fridge list after the app is force-stopped and reopened. | US-04 | Must have |
| AC-10 | Share a new item | An item added on phone A appears in phone B's Fridge list within 5 seconds, without restarting the app. | US-03 | Must have |
| AC-11 | Share used and discarded items | Marking an item used or discarded on phone B removes it from phone A's active Fridge list within 5 seconds. | US-03 | Must have |
| AC-12 | Sync after being offline | An item added on phone A while it is offline appears on phone B within 5 seconds after phone A reconnects, and is not duplicated. | US-04 | Must have |
| AC-13 | Show the household offline | With airplane mode on, the Household tab still shows the household name, members, and code last seen online. | US-04, US-05 | Should have |
| AC-14 | Open item details | Tapping an item in the Fridge list opens a detail screen showing its name, date and what the date means, location, quantity, who added it, and whether it is shared. | US-06 | Must have |
| AC-15 | Mark used or discarded | Tapping Mark used or Mark discarded on the detail screen removes the item from the active Fridge list and returns to the list. | US-06 | Must have |
| AC-16 | Edit an item | Changing the name, date, location, or quantity on the detail screen and saving shows the new values in the Fridge list, and on the other members' phones within 5 seconds. | US-06 | Should have |
| AC-17 | Show household activity | The Household tab lists who added, used, or discarded which item, newest first. A change made on phone A shows on phone B within 5 seconds. | US-07 | Should have |
| AC-18 | Remind before expiry | An item that expires within 2 days triggers one reminder per day, built from the items currently in the Fridge list and not from sample data. | US-08 | Must have |
| AC-19 | Open the item from a reminder | Tapping a reminder opens that item's detail screen. A reminder that covers several items opens the Fridge tab. | US-08 | Should have |
| AC-20 | Choose reminder settings | Turning reminders off in Settings stops them. Choosing 1, 2, or 3 days changes how far ahead of the date an item is reminded. | US-08 | Should have |
| AC-21 | Show changes waiting to sync | With airplane mode on, adding, editing, using, or discarding items shows "You're offline. N changes will sync when you reconnect." on the Fridge tab, with N the number of changes not yet uploaded. The message does not show while the phone is online, and it disappears when the connection returns. | US-04 | Should have |
| AC-22 | Upload queued changes | After the connection returns, queued adds, edits, used, and discarded changes upload without reopening the app, and no item is duplicated. | US-04 | Must have |
| AC-23 | Show how this week went | The Insights tab says how many of the items finished this week (Monday to Sunday) were used up, as "6 of 7 items used up", and how many were thrown out. Counts are in units: an item with quantity 3 that is marked used counts as 3. A sentence compares it with last week ("Better than last week, when 4 of 7 were used up"), another says how many used-up items were still before their date, and a card says how many days it has been since anything was thrown out. A chart shows the last four weeks; tapping a week shows its numbers. | US-09 | Should have |
| AC-24 | Show what is thrown out most | Insights lists up to three item names thrown out most often in the last four weeks, most first, with how many times and about how many days each usually lasted from being added. Names that differ only in capital letters or spaces count as one. When the top item was thrown out at least twice, a tip suggests buying less of it or freezing some. | US-09 | Should have |
| AC-25 | Point out items past their date | When items in the Fridge list are past their date, Insights says how many, and its Open Fridge button opens the Fridge tab. | US-09 | Should have |
| AC-26 | Explain an empty dashboard | With no items marked used or discarded in the last four weeks, Insights explains how to fill it instead of showing zeros. | US-09 | Should have |
| AC-27 | Use one unit | On the detail screen of an item with quantity 3, tapping Use one changes the quantity shown to 2, and the item stays in the Fridge list. The same change shows on a second phone in the household within 5 seconds. | US-10, US-03 | Should have |
| AC-28 | Use the last unit | On the detail screen of an item with quantity 1, there is no Use one button; tapping Mark used marks the item used: the screen closes, the Fridge shows a confirmation, and the item leaves the Fridge list. Taking the quantity from 2 to 1 with Use one hides the button. | US-10 | Should have |
| AC-29 | Count units in Insights | Marking an item with quantity 3 as used adds 3 to this week's used count in Insights, and tapping Use one on it adds 1. Marking an item with quantity 2 as discarded adds 2 to this week's thrown-out count, and the most-thrown-out list counts those 2. | US-09, US-10 | Should have |
| AC-30 | Switch households | After a member of household A joins household B, the Fridge, Insights and the Household activity feed show household B's items and activity, none of household A's. Items the member kept private stay on their phone. | US-02, US-03 | Should have |
| AC-31 | Ask for the camera | The first time the Scan tab opens, the app asks for camera access. Denying it shows "Camera access needed" with an Allow camera button; allowing it shows the live camera preview. | US-12 | Must have |
| AC-32 | Take and review a photo | Tapping Take photo shows the photo with Retake and Use photo. Retake returns to the live preview and nothing is read. | US-12 | Must have |
| AC-33 | Read the name and date | Tapping Use photo on a clear label printed "Whole Milk" and "BEST BY 11/02/2026" shows "Reading the label…", then "Here's what we read" with the date "Best by · Nov 2, 2026". Continue opens Confirm item with the name "Whole Milk" and that date filled in. The name offered is the first line with letters, top to bottom, that is not one of the dates. This works with airplane mode on. | US-12, US-04 | Must have |
| AC-34 | Understand common date formats | Each of these labels is read as Nov 2, 2026: "11/02/2026", "11-02-26", "2026-11-02", "Nov 2, 2026", "02 NOV 2026", "02NOV26". A month with no day ("NOV 2026", "11/2026") is read as the last day of that month. A first number above 12 is read as the day ("25/11/2026" is Nov 25, 2026). A date with no year ("NOV 02", "01/15") is read as the next time that day comes. | US-12 | Must have |
| AC-35 | Say what the date means | A date next to "Best by", "Best before", "Best if used by", "BB" or "Enjoy by" is shown as Best by; next to "Use by", "EXP", "Expires" or "Expiry" as Use by; next to "Sell by" or "Display until" as Sell by. The words may be on the line above the date. A date with none of these is shown as "Date", and Confirm item has "Not sure" chosen. | US-12 | Should have |
| AC-36 | Leave out numbers that are not dates | A date more than 2 years in the past or more than 10 years ahead is not offered. A block of 6 or 8 digits with no date word beside it (a lot number such as "20261102") is not offered. The same date printed twice is offered once. | US-12 | Should have |
| AC-37 | Choose between several dates | When the label has more than one date, Continue opens "Which date?" listing each with what it means and the text it was read from, dates next to a date word first. Tapping one opens Confirm item with that date; "None of these" opens Confirm item with no date chosen. | US-12 | Must have |
| AC-38 | Explain a label that cannot be read | A photo with no text shows "Couldn't read any text" and what to try; Continue is off, and Retake and Enter manually work. A photo with text but no date shows "Couldn't read a date"; Continue opens Confirm item with the date left to choose. A photo that could not be taken or read shows a message asking to try again. | US-12, US-13 | Must have |
| AC-39 | Warn about bad lighting | With the camera pointed at a dark scene, the preview shows "Too dark to read the label"; with a bright reflection in the middle of the frame it shows "Glare on the label. Tilt the item." A bright light at the edge of the frame shows neither. On a phone with a flash, the flash button turns the light on and off. A photo taken in bad light says so on the review screen. | US-12 | Should have |
| AC-40 | Confirm or enter an item | On Confirm item and on Add an item (from the + button on the Fridge, or Enter manually on Scan), Save with no name shows "Enter a name for the item" and with no date shows "Choose the date on the label", and nothing is saved. With both, Save returns to the Fridge, where the item is listed with its name, date and location. Quantity stays between 1 and 99. With "Share with household" off, the item's detail screen says "Only you, on this phone" and the item does not appear on other members' phones. | US-12, US-13 | Must have |
| AC-41 | Leave a household | Tapping Leave household on the Household tab and confirming removes the member from the other members' Household lists within 5 seconds, and opens "Set up your household" on the leaver's phone. The leaver's Fridge, Insights and activity feed show none of that household's items or activity; their private items are still there. With no connection, leaving shows an error and changes nothing. | US-05 | Should have |
| AC-42 | Reset a forgotten password | Forgot password on the Sign in screen with a valid email shows "Check your email for a reset link" and sends the email, whether or not an account uses that address. A blank or invalid email shows an error under the email field and sends nothing. With no connection it shows the network error instead of the confirmation. | — | Should have |
| AC-43 | Resolve a conflicting edit | When phone A and phone B change the same item while offline and both reconnect, the phone whose change would be overwritten shows a dialog with both versions and the choices Keep mine and Keep theirs, and the choice shows on both phones within 5 seconds. Changes to different items never show the dialog. (Final milestone) | US-11 | Should have |
| AC-44 | Explain empty and failed states | With the Mine or Shared filter chosen and no matching items, the Fridge says so and offers All. A failed save, sign-in, household create or join, or scan shows a message saying what went wrong and what to try, instead of nothing. | US-03, US-04 | Should have |
| AC-45 | Choose light or dark | Settings has Appearance with System, Light and Dark. Tapping Dark shows every screen with light text on a dark background straight away, without restarting; Light does the reverse; System follows the phone's dark theme setting. The choice is still in place after the app is closed and reopened, and the Welcome and sign-in screens use it too. | US-14 | Should have |

AC-14 to AC-22 were added for M3 (T-22), and AC-23 to AC-26 for the Insights dashboard, which moved from M4 to M3 (T-31). AC-27 and AC-28 were added for Use one (T-32), AC-29 for counting units in Insights (T-33), and AC-30 for switching households (T-34). AC-31 to AC-40 cover scanning, date parsing and the confirm and manual-entry screens (T-41); they describe what was built in M1 and M2. AC-41 to AC-44 were added when M4 was planned: leaving a household (T-37), forgot password (T-38), the conflict dialog (T-46, Final milestone) and empty and failed states (T-36). AC-45 was added for dark mode (T-50).

## 4. Quality Requirements

**Due: M2.** List two to four requirements that apply across features. Make them observable, like acceptance criteria.

| ID | Requirement | How It Is Checked |
|----|-------------|-------------------|
| QR-01 | Every must-have feature that does not need the server (viewing and saving items) works with airplane mode on. | Repeat the must-have checks for AC-09 with airplane mode on. |
| QR-02 | A change made on one phone shows on a second phone in the same household within 5 seconds on a working connection. | Time it with two emulators signed in as different members. |
| QR-03 | Every visible string comes from `strings.xml`, not from Kotlin code. | Search the source for hard-coded text and run Android Lint. |
| QR-04 | Only members of a household can read or change its items. | Sign in as a user outside the household and confirm Firestore denies the read once the fixed security rules are published (T-35). |

## 5. Open Questions

- Can one user belong to more than one household? The Firestore layout stores a single `householdId` per user, so the app assumes no.
- What happens to a member's items when they leave a household? Decided in T-37: the same as switching households (AC-30 and AC-41). The household's shared items stay for the other members, they leave the leaver's phone, and the leaver's private items stay.
- How are simultaneous edits to one item resolved? Decided in T-46: when an upload would replace a roommate's different save of the same item, the phone shows both versions and the user keeps one (AC-43). The edit is not lost if the dialog is put off. Edits to different items never ask.
