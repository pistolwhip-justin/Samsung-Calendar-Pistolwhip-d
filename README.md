# Samsung Calendar Pistolwhip'd

A native Android companion for Samsung Calendar, beginning with a daily food-event review workflow.

## Project goal
Keep Samsung Calendar as the calendar interface while adding a safe, local workflow to review today's events whose Notes/Description contains one of three markers: `feed`, `shop`, or `grab`.

The user reviews matching events individually, checks each event they intend to keep, reviews the proposed deletions, and explicitly confirms. Unchecked matching events are candidates for deletion. Unrelated events must never be touched.

## Current status
Planning and kickoff baseline. No app implementation or APK exists yet. See [CURRENT-STATE.md](CURRENT-STATE.md).

## Key documents
- [Project overview](PROJECT-OVERVIEW.md)
- [Architecture](ARCHITECTURE.md)
- [Roadmap](ROADMAP.md)
- [Backlog](BACKLOG.md)
- [Decisions](DECISIONS.md)
- [Acceptance tests](docs/testing/ACCEPTANCE-TESTS.md)
- [Security and privacy](docs/security/SECURITY.md)
- [Current state](CURRENT-STATE.md)

## Constraints
- Android-first; target device is Samsung Galaxy A17 (SM-A176U, Android 17).
- Native Kotlin Android app; no Termux or Python runtime.
- Samsung Calendar remains the user's calendar UI.
- No Google Play distribution. GitHub Actions builds and GitHub Releases are the intended APK delivery path.
- No paid apps, subscriptions, ads, or paid feature gates.
- No cloud calendar backend is required for the initial local workflow.
- No automatic destructive action: preview and explicit confirmation are required.
- Do not import or apply `development-protocols-n-assets` until the separate protocol-refinement discussion and explicit merger approval.

## Development status
The Pistolwhip'd Productions autonomous crew is not yet deployed. This repository is being initialized directly through ChatGPT/GitHub until the authenticated bridge and PM workflow are operational. This is not evidence that a PM agent has run.
