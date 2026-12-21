# MASA Voice Assistant

An independent Android voice assistant project, separate from all MIDO and other MASA repositories.

## Product direction
- Native Android application built with Kotlin and Jetpack Compose.
- MASA floating assistant bubble as the primary interaction surface; full settings and diagnostics stay inside the app.
- Arabic and English voice/text interaction, prioritizing natural Egyptian Arabic and a feminine voice.
- Hybrid AI architecture: local capabilities where practical, optional cloud providers behind explicit configuration.
- Android diagnostics and device actions are permission-scoped, auditable, and never bypass platform security.
- Self-protection and recovery for app services, configuration, and safe rollback.

## Current milestone
Repository foundation and a minimal Android app scaffold. Voice recognition, speech synthesis, overlay service, AI providers, memory, and device diagnostics are planned but not yet implemented.

## Build
Requires JDK 17 and Android SDK 35. Run `gradle :app:assembleDebug`.

## Security
No root requirement. No silent destructive or external-sharing actions. Request permissions only when needed. Keep credentials out of source control. Verify every device repair with a post-action check.

## License
Proprietary — all rights reserved unless a separate license is added.
