# CYBER SMS

A dark neon-green Android UI prototype for consent-based business SMS workflows in Sri Lanka.

## Current status
- Android Studio source project
- Customer/staff-oriented message-template workflow (10 starter templates)
- Recipient consent confirmation before adding a demo record
- Local session demo history
- **Demo mode only:** this version does not send SMS and does not connect to Text.lk.

## Build
1. Open this repository in Android Studio.
2. Install Android SDK 35 if prompted.
3. Sync Gradle, then select **Build → Build APK(s)**.

## Text.lk integration — important
Do not put a Text.lk API token in the Android app, source code, GitHub, or an APK. Anyone who extracts the APK can recover embedded secrets. Live integration needs a secure server-side component that stores the token privately and enforces recipient consent, opt-out handling, rate limits, and audit logs. The Text.lk endpoint/payload and sender ID must be checked against the provider's current documentation before enabling sending.

This repository intentionally contains no API token and no repeated/bulk-message feature. Use only for recipients who have agreed to receive relevant business messages.
