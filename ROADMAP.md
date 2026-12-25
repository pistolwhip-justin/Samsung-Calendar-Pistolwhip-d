# Roadmap

## Milestone 0 — Kickoff and requirements
- [x] Record user workflow and device constraints.
- [x] Define local-first architecture.
- [x] Define safety invariants.
- [ ] Resolve marker parsing and recurring-event questions.

## Milestone 1 — Native app foundation
- [ ] Create Kotlin Android project.
- [ ] Set distinct Pistolwhip'd app label and application ID.
- [ ] Establish Material 3 UI baseline.
- [ ] Add GitHub Actions debug/release build workflow.
- [ ] Verify reproducible build.

## Milestone 2 — Calendar read-only workflow
- [ ] Request calendar read permission.
- [ ] Query today's instances with local day boundaries.
- [ ] Display title, time, calendar, Notes.
- [ ] Match supported markers.
- [ ] Unit-test matching and date-boundary behavior.
- [ ] Verify on Samsung Galaxy A17.

## Milestone 3 — Selection and deletion preview
- [ ] Per-event keep checkboxes (default checked).
- [ ] Build deletion candidate list.
- [ ] Show preview with event details.
- [ ] Handle stale/missing events safely.
- [ ] Add explicit confirmation gate.

## Milestone 4 — Confirmed deletion
- [ ] Request write permission only when needed.
- [ ] Revalidate candidates immediately before deletion.
- [ ] Delete eligible non-recurring events only.
- [ ] Report successes/failures.
- [ ] Test that unrelated and checked events remain untouched.

## Milestone 5 — Release candidate
- [ ] Independent code review.
- [ ] QA regression and device test.
- [ ] Security/privacy review.
- [ ] README and release notes updated.
- [ ] Versioned APK attached to GitHub Release.
- [ ] SHA-256 checksum published.

## Later / not committed
- Occurrence-specific recurring event handling after dedicated safety testing.
- Optional app-native reminder/notification.
- Any ChatGPT-to-app integration, only after a supported mechanism is established.
