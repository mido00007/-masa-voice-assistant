# Delivery Roadmap

## Milestone 0 — Foundation
- [x] Independent private GitLab project.
- [x] Android Kotlin/Compose scaffold.
- [x] Initial CI definition and APK artifact path.
- [ ] Validate first pipeline and correct runner/image assumptions.

## Milestone 1 — Product shell
- [ ] Conversation screen and floating bubble prototype.
- [ ] In-app settings dashboard.
- [ ] Arabic/English localization and accessibility.

## Milestone 2 — Voice
- [ ] Compare ASR on Egyptian Arabic, MSA, English, and mixed speech.
- [ ] Compare feminine TTS voices; verify Egyptian quality with listening tests.
- [ ] Microphone permission, listening indicator, cancellation, background behavior.

## Milestone 3 — Intelligence
- [ ] Hybrid AI provider interface.
- [ ] Local memory with user controls.
- [ ] Allow-listed Android actions with confirmation and audit log.

## Milestone 4 — Android care and resilience
- [ ] Read-only device diagnostics.
- [ ] Verified repair workflows using supported APIs.
- [ ] Recovery journal, health checks, safe rollback, regression tests.

## Release gate
No release claim until CI passes on the commit SHA, APK installs and launches on supported devices, permission flows are verified, and voice quality is measured separately per language profile.
