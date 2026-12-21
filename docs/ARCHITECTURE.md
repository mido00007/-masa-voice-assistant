# Architecture Baseline

## Planned module boundaries
- **app-shell**: Compose UI, navigation, accessibility, lifecycle.
- **assistant-bubble**: overlay permission flow and foreground service; never bypasses Android restrictions.
- **voice**: speech recognition and synthesis adapters; Egyptian Arabic, MSA, and English quality profiles.
- **conversation**: sessions, context, cancellation, and tool routing.
- **ai-engine**: provider-neutral local/cloud interfaces with explicit provider selection and privacy controls.
- **memory**: local persistence, retention controls, export/delete actions.
- **android-diagnostics**: read-only inventory and diagnostics first; repairs only through supported APIs.
- **self-protection**: health checks, crash-safe state, configuration backup, recovery journal, verified rollback.
- **security**: permission gates, consent records, redaction, secret handling, audit events.

## Runtime policy
No root by default. Device operations use public Android APIs and explicit permissions. Actions that delete, transmit, purchase, change security settings, or affect others require confirmation. Unsupported operations are reported as unavailable, never simulated.

## Privacy
Cloud AI is optional. Disclose data flow before sending user content to a cloud provider. Secrets belong in secure local storage or protected CI variables, never source files.

## Delivery sequence
1. Reproducible build and CI.
2. Compose interaction shell and settings.
3. Speech engine evaluation with Arabic/English test sets.
4. Bubble service and Android permission lifecycle.
5. Hybrid AI and local memory.
6. Device diagnostics and safe action framework.
7. Self-protection, recovery, security and accessibility tests.
8. Release signing, APK validation, device test matrix.
