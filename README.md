<img src="./docs/assets/icon/icon.png" alt="FridgeLens icon" width="96">

# FridgeLens

FridgeLens is an Android app that turns a quick camera scan of a food label into an expiration reminder and a shared fridge inventory for roommates. It is built for college students who share a fridge and want to stop forgetting food or buying duplicates.

**Start here:** [INDEX](./INDEX.md)

## Team

- Arnav Batra
- Tejal Kotalwar
- Hriday Thakkar

Built for CS 407 (University of Wisconsin-Madison, Fall 2026).

**Milestone roles:** [docs/ROLES.md](./docs/ROLES.md)

## Repository Layout

Project documents are at the root of this repository. All app source code is in the `code/` folder.

```
README.md, INDEX.md, spec.md, design.md, plan.md
docs/     Supporting documents and assets
code/     App source code
```

## Setup

| Item | Detail |
|------|--------|
| Development tools | Android Studio 2026.1 |
| Language and SDK | Kotlin with Android SDK (compile SDK 37), Jetpack Compose |
| Target platform | Android 8.0 (API 26) or higher, emulator or physical device |

1. Clone this repository: `git clone https://github.com/Hriday-Thakkar/FridgeLens-public.git`
2. Open the `code/` folder (not the repository root) in Android Studio and let Gradle sync.
3. Android Studio creates `code/local.properties` for your SDK path; it is ignored by Git. If you build from a terminal, set `JAVA_HOME` to Android Studio's bundled JDK (on macOS, `/Applications/Android Studio.app/Contents/jbr/Contents/Home`).
4. Firebase: `code/app/google-services.json` holds placeholder values, so the app builds but cannot sign in or sync. Create your own Firebase project and replace this file with yours. For Google sign-in to work on your machine, run `./gradlew signingReport` from `code/`, copy the SHA-1 for the `debug` variant, and add it to your Firebase project under Project settings → Your apps → Add fingerprint.
5. Select an emulator or device and click **Run**. Google sign-in needs an emulator image with Google Play.

## Checks

Run these commands from the `code/` folder. | Check | Command |
|-------|---------|
| Build | `./gradlew assembleDebug` |
| Unit tests | `./gradlew testDebugUnitTest` |
| Instrumented tests (needs a running emulator or device) | `./gradlew connectedDebugAndroidTest` |
| Release build | `./gradlew assembleRelease` |

The release APK is written to `code/app/build/outputs/apk/release/app-release.apk`. It is signed with your debug key unless `code/keystore.properties` exists (not committed) with `storeFile`, `storePassword`, `keyAlias` and `keyPassword`; `storeFile` is a path from `code/`. A build signed with a new key needs its SHA-1 added in Firebase before Google sign-in works, the same way as step 4 of Setup.

To confirm the app meets its requirements, check the acceptance criteria in [spec.md](./spec.md). Record results in [docs/TESTING.md](./docs/TESTING.md).
