# 📅 Samsung Calendar Pistolwhip'd

![Android](https://img.shields.io/badge/Platform-Android-green)&nbsp;&nbsp;![Status](https://img.shields.io/badge/Status-Test%20Build%200.1.4-orange)&nbsp;&nbsp;![Development Protocols](https://img.shields.io/badge/Protocols-1.1.7-informational)

A small Android companion for the food-planning events already living in Samsung Calendar. The goal is to make the daily **#feed / #shop / #grab** cleanup quick, deliberate, and safe—without replacing your calendar app or handing your calendar data to another service.

## 🎯 What We're Building

The app will read today's event occurrences from Android's Calendar Provider, inspect **Notes only**, and show each matching occurrence as its own checklist item.

- 🏷️ Match the exact hashtags `#feed`, `#shop`, and `#grab`—one or any combination.
- ☑️ Checked means keep.
- ⬜ Unchecked means proposed for deletion.
- 🔍 Review the exact occurrence before anything changes.
- 🛑 Nothing is deleted until you explicitly confirm.
- 🔁 Recurring series stay intact: only the unchecked occurrence(s) for that day may be deleted/canceled.
- 🔒 Calendar content stays on the device.

Samsung Calendar remains the calendar UI. This repository is the companion app—not a calendar replacement.

## 📂 Repository Map

```text
├── README.md
├── AGENTS.md
├── PROJECT-OVERVIEW.md
├── ARCHITECTURE.md
├── CURRENT-STATE.md
├── BACKLOG.md
├── DECISIONS.md
└── docs/
    ├── testing/
    │   └── ACCEPTANCE-TESTS.md
    └── security/
        └── SECURITY.md
```

## 📱 Target & Constraints

- **Device baseline:** Samsung Galaxy A17 (SM-A176U), Android 17.
- **Implementation:** Native Kotlin Android app.
- **Calendar access:** Public Android Calendar Provider APIs.
- **Distribution:** GitHub Actions builds and GitHub Releases.
- No Termux or Python runtime.
- No Google Play distribution, paid app dependencies, ads, or subscriptions.
- No cloud calendar backend; calendar content remains local.
- No unattended/background deletion.

## 🚧 Current Status

A test-only Safety Lab APK is available in [GitHub Releases](https://github.com/pistolwhip-justin/Samsung-Calendar-Pistolwhip-d/releases). Version 0.1.4 lets you explicitly choose the writable destination calendar, remembers the selected test series across app restarts, clears stale series IDs when switching calendars, checks for duplicate test series across calendars, and labels the action Delete this occurrence. It only operates on its uniquely named disposable series. Samsung Calendar UI and account-sync behavior still require physical-device verification. See [CURRENT-STATE.md](CURRENT-STATE.md) and [acceptance tests](docs/testing/ACCEPTANCE-TESTS.md).

## 🧭 Development

This project follows the shared [Pistolwhip'd Development Protocols](https://github.com/pistolwhip-justin/development-protocols-n-assets), currently version **1.1.7**. Read [AGENTS.md](AGENTS.md) before development work.

The global protocols' test/readiness expectations apply without adding a separate formal phase-plan system. The README is reviewed and updated as the project changes. APK releases must follow the protocol's GitHub Release and verified in-chat attachment requirements.

## 🧪 Testing & Safety

See [acceptance tests](docs/testing/ACCEPTANCE-TESTS.md) and [security/privacy](docs/security/SECURITY.md). Occurrence-only recurring-event deletion is a hard safety gate: if the provider cannot guarantee that other occurrences and the series remain unchanged, the app must not delete.

## ⚠️ Limitations

The existing ChatGPT morning reminder does not currently read the phone's calendar or communicate selections to this app. That integration must not be assumed. The app's own event checklist is the local selection interface unless a supported bridge is designed and approved.

---

Last updated: 2026-12-25
