# Restaurant Apps (Android + iOS)

Native customer apps for a pizza/fast-food restaurant, each with a small role-based staff area.
**This repository contains apps only.** The PHP website/backend was deleted at the user's
explicit request; the apps expect an API implementing `docs/API.md`.

```
restaurant-app/
â”œâ”€â”€ android/   Kotlin + Java, Jetpack Compose, minSdk 24, Gradle Kotlin DSL
â”œâ”€â”€ ios/       Swift 5.9+ SwiftUI, iOS 16+, Swift Package + Xcode project
â”œâ”€â”€ docs/      API.md, setup guides, test checklist
â””â”€â”€ .github/   CI workflows
```

## Defaults used

* One monorepo, default branch `main`, public repo: https://github.com/webdevfreelance11-u/rest

* Android debug base URL: `10.0.2.2` (emulator) or LAN IP from untracked `local.properties`.
* Android release base URL: placeholder HTTPS domain in `build.gradle.kts`.
* iOS debug/release URLs are supplied via untracked `.xcconfig` files.
* No table booking anywhere (no screen, route, button, API endpoint or admin tab).

## Quick start

Clone:

```bash
git clone https://github.com/webdevfreelance11-u/rest.git
cd rest
```

### Android
```bash
cd android
cp local.properties.example local.properties   # set sdk.dir and api.base.url
./gradlew assembleDebug
./gradlew test lint
# Open android/ in Android Studio and run on an emulator or device.
```
Emulator reaches host XAMPP at `http://10.0.2.2/rest/api/v1/`; a real phone uses the PC LAN IP.
Debug build permits cleartext HTTP only for local hosts. Release uses HTTPS.

### iOS
```bash
open ios/RestaurantApp.xcodeproj        # macOS/Xcode required
# Or open ios/RestaurantApp/Package.swift as a Swift package.
```
Copy `ios/Config/Debug.xcconfig.example` â†’ `Debug.xcconfig` and
`Release.xcconfig.example` â†’ `Release.xcconfig`. Real xcconfig files are gitignored.

## Features

Customer: splash/onboarding, home, menu with search/filters, dish detail, offers, cart with
server-validated promo, checkout (dine-in/takeaway/delivery, COD, loyalty redemption),
order confirmation + tracker, auth, dashboard, orders with refresh, loyalty, profile,
about/contact/privacy/terms. Staff: dashboard, orders + status updates + invoice,
menu CRUD, customers, promos, loyalty settings, reports + CSV, settings (role-based).
Online payment is a clearly labelled placeholder.

See `docs/SETUP.md` and `docs/TEST_CHECKLIST.md`.

