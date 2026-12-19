# v0.1.0

First working scaffold of the native restaurant apps.

## Included
- Android: Kotlin/Compose customer screens, Java Retrofit/OkHttp data layer, Hilt, Room/DataStore/Security dependencies, role-based staff shell, unit-test scaffolding.
- iOS: SwiftUI customer screens, async/await API client with token refresh, Keychain storage, theme store, role-based staff shell, Swift package + Xcode project config.
- Docs: API contract, setup guide, test checklist, Postman starter collection.
- CI: Android debug build/test/lint, iOS simulator build logs, contract check.

## Scope change
Per user instruction, the PHP website/backend was deleted. This repository contains apps only and expects an external API implementing `docs/API.md`.

## Not included / not verified
- No reservations feature anywhere.
- Android/iOS builds were not run locally (no Android SDK/JDK/Xcode in this environment); CI workflows are provided.
- Font binaries, signing keystores, real config files and API secrets are intentionally excluded.
