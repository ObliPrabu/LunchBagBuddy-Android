# LunchBag Buddy

Shown to people as "LunchBag Buddy" (renamed 2026-12-12; an app called LunchPick already exists). Folders, code names and the app ID com.obliprabu.lunchpick keep the old name on purpose, so Firebase keeps working.

Helps a parent decide what to give their kid (breakfast, lunch, snack, dinner) from the foods they want to use. Diets, gluten-free, allergies, won't-eat list, favorites. No AI; works offline. Optional Google sign-in (Firebase Auth) or guest - the profile stays on the phone either way (no cloud sync). Setup: FIREBASE_SETUP.md. Never commit google-services.json or GoogleService-Info.plist.

- Android (this folder, Kotlin). iOS (SwiftUI, xcodegen) is in `~/Downloads/LunchPick (iOS version)`.
- Foods and lunches: edit `tools/recipes.py`, run it, and both apps' LunchData files are rewritten.
- Picking rules live in `LunchPicker.kt` and `LunchPicker.swift`; change both together.
- Android tests: `./gradlew testDebugUnitTest`. iOS logic tests: `./tests/run.sh` in the iOS folder.
- Do not start emulators or simulators unless asked.
