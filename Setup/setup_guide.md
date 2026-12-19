# Setup

## Apps only
The PHP backend was removed at the user's request. Provide any API that matches `API.md`.

### Android (Android Studio)
1. Copy `android/local.properties.example` → `android/local.properties`; set `sdk.dir`.
2. Emulator: default `http://10.0.2.2/rest/api/v1/` works with host XAMPP.
3. Real phone: set `api.base.url=http://<PC-LAN-IP>/rest/api/v1/`; allow firewall access.
4. `./gradlew assembleDebug` then install `app-debug.apk`, or press Run in Android Studio.
5. Release: set a real HTTPS URL in `android/app/build.gradle.kts` release `buildConfigField`,
   create a signed keystore outside the repo, then `./gradlew assembleRelease`.

### iOS (Xcode, macOS required)
1. Copy the two `.xcconfig.example` files in `ios/Config/` to `.xcconfig` files.
2. Open `ios/RestaurantApp.xcodeproj`, select the simulator destination, press Run.
3. Real iPhone: select your team in Signing; TestFlight requires an Apple Developer account.

Bundled fonts: place `Fraunces.ttf` and `Inter.ttf` in `android/app/src/main/res/font/`
and add them to iOS project resources. Font binaries are not included in this repo.

## Git
Default branch `main`. Feature branches: `feat/android-customer`, `feat/ios-customer`, etc.
Never commit `.env`, `local.properties`, real `.xcconfig`, keystores or uploads.
Before each push: `git diff --cached | Select-String -Pattern 'password|token|secret|apikey'`.
