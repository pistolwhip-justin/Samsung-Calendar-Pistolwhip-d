# 📅 Samsung Calendar Pistolwhip'd

![Android](https://img.shields.io/badge/Platform-Android-green)&nbsp;&nbsp;![Status](https://img.shields.io/badge/Status-Kickoff-blue)&nbsp;&nbsp;![Development Protocols](https://img.shields.io/badge/Protocols-1.1.7-informational)

A small Android companion for the food-planning events already living in Samsung Calendar. The goal is to make the daily **feed / shop / grab** cleanup quick, deliberate, and safe—without replacing your calendar app or handing your calendar data to another service.

## 🎯 What We're Building

The app will read today's events from Android's Calendar Provider, find the food-planning markers in event Notes, and show each matching event as its own checklist item.

- ☑️ Checked means keep.
- ⬜ Unchecked means proposed for deletion.
- 🔍 Review the exact events before anything changes.
- 🛑 Nothing is deleted until you explicitly confirm.
- 🔒 Calendar content stays on the device.

Samsung Calendar remains the calendar UI. This repository is the companion app—not a calendar replacement.

## 📂 Repository Map

```text
├── README.md
├── AGENTS.md
├── PROJECT-OVERVIEW.md
├── ARCHITECTURE.md
├── CURRENT-STATE.md
├── ROADMAP.md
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
- No cloud calendar backend for the initial local workflow.
- No unattended/destructive background cleanup.

## 🚧 Current Status

This is the kickoff and requirements baseline. There is no app implementation or APK yet. See [CURRENT-STATE.md](CURRENT-STATE.md) and [ROADMAP.md](ROADMAP.md).

## 🧭 Development

This project follows the shared [Pistolwhip'd Development Protocols](https://github.com/pistolwhip-justin/development-protocols-n-assets), currently version **1.1.7**. Read [AGENTS.md](AGENTS.md) before development work.

Development is phased and test-gated. The README is reviewed and updated in every phase. APK releases must follow the protocol's GitHub Release and verified in-chat attachment requirements.

## 🧪 Testing & Safety

See [acceptance tests](docs/testing/ACCEPTANCE-TESTS.md) and [security/privacy](docs/security/SECURITY.md). The initial release excludes recurring-event deletion until occurrence-specific behavior is proven safe.

## ⚠️ Limitations

The existing ChatGPT morning reminder does not currently read the phone's calendar or communicate selections to this app. That integration must not be assumed. The app's own event checklist is the local selection interface unless a supported bridge is designed and approved.

---

Last updated: 2026-12-25
