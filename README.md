# FUNDLY_FARMCREDIT(FFC) Mobile

Native mobile clients for the FUNDLY_FARMCREDIT(FFC) decentralised inheritance vault.

## Platforms

| Platform | Language | Min OS |
|----------|----------|--------|
| Android  | Kotlin / Jetpack Compose | Android 9 (API 28) |
| iOS      | Swift / SwiftUI | iOS 17 |

## Structure

```
FUNDLY_FARMCREDIT(FFC)-Mobile/
├── android/               # Kotlin/Compose Android app
│   ├── app/
│   │   ├── src/main/      # Application source
│   │   │   ├── java/com/fundlyfarmcredit/
│   │   │   │   ├── api/           # Ktor HTTP client + infrastructure
│   │   │   │   ├── di/            # Hilt dependency injection
│   │   │   │   ├── models/        # Shared Kotlin data models
│   │   │   │   ├── services/      # Biometric, passkey, push, offline queue
│   │   │   │   ├── ui/            # ViewModels, screens, navigation
│   │   │   │   └── widget/        # Home-screen vault status widget
│   │   │   └── res/
│   │   ├── src/test/      # Unit tests (JUnit + MockK)
│   │   └── src/androidTest/ # Instrumented UI tests (Compose)
│   └── gradle/
│       └── libs.versions.toml
│
├── ios/FundlyFarmcredit/         # Swift/SwiftUI iOS app
│   ├── Sources/
│   │   ├── App/           # App entry point
│   │   ├── Models/        # Swift data models
│   │   ├── Services/      # API client, passkey, biometric, notifications, offline
│   │   ├── ViewModels/    # ObservableObject stores
│   │   ├── Views/         # SwiftUI views
│   │   └── Widget/        # WidgetKit vault status widget
│   └── Tests/             # XCTest unit tests
│
├── shared/
│   └── api-contract.md    # API contract shared between platforms
│
└── docs/                  # Mobile-specific documentation
```

## Prerequisites

### Android
- Android Studio Ladybug or later
- JDK 17
- Android SDK 35

### iOS
- Xcode 15+
- iOS 17 SDK

## Quick Start

### Android

```bash
# Open android/ in Android Studio, or run from CLI:
./gradlew :app:assembleDebug
./gradlew :app:test
./gradlew :app:connectedAndroidTest
```

### iOS

```bash
# Open ios/FundlyFarmcredit/Package.swift in Xcode, or run tests from CLI:
xcodebuild test \
  -scheme FundlyFarmcreditTests \
  -destination 'platform=iOS Simulator,name=iPhone 16'
```

## Configuration

Copy `.env.example` to `.env` and set:

```env
# Android
ANDROID_API_BASE_URL=https://api.fundly-farmcredit-ffc.app/v1

# iOS — set in Info.plist or scheme environment
IOS_API_BASE_URL=https://api.fundly-farmcredit-ffc.app/v1
```

## Key Features

- **Passkey / WebAuthn authentication** — no passwords or seed phrases
- **Vault dashboard** — list vaults, check in, create new vaults
- **Biometric confirmation** — Face ID / Touch ID / fingerprint before check-in
- **Offline queue** — check-ins queued locally and synced when back online (Android)
- **Push notifications** — FCM (Android) and APNs (iOS) for expiry warnings
- **Home screen widgets** — live TTL countdown on the home screen
- **Universal / deep links** — `fundlyfarmcredit://vault/{id}/{action}` scheme
- **2FA support** — TOTP, SMS, and email second factor per vault

## API Contract

See [`shared/api-contract.md`](shared/api-contract.md) for the full REST + WebSocket contract between the mobile apps and the backend.

The backend lives in the companion **FUNDLY_FARMCREDIT(FFC)-Protocol** repository.

## Contributing

1. Fork the repo
2. Create a feature branch
3. Submit a pull request

See the root [CONTRIBUTING.md](CONTRIBUTING.md) for guidelines.
