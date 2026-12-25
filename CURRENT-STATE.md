# Current State

## Repository
[Samsung Calendar Pistolwhip'd](https://github.com/pistolwhip-justin/Samsung-Calendar-Pistolwhip-d)

## Development standard
- [x] Read global `AGENTS.md`.
- [x] Read current `DEVELOPMENT_PROTOCOLS.md` version 1.1.7.
- [x] Read `PROJECT_INFRASTRUCTURE.md` and `NEW_PROJECT_PROMPT.md`.
- [x] Inspect the user's current GitHub profile README for project README style.
- [x] Apply the global protocols to this repository.
- [x] Root README links to the authoritative global protocol source.
- [x] Confirm optional infrastructure selections.

Authoritative protocol source: https://github.com/pistolwhip-justin/development-protocols-n-assets

## Completed
- [x] User-created repository verified.
- [x] Project purpose and initial workflow documented.
- [x] Initial architecture, backlog and acceptance criteria documented.
- [x] PM intake issue opened and updated with confirmed requirements: [#1](https://github.com/pistolwhip-justin/Samsung-Calendar-Pistolwhip-d/issues/1).
- [x] Corrected initial protocol assumption: global development protocols apply now; the separate Pistolwhip'd Productions automation system is not a prerequisite.
- [x] Confirmed exact Notes-only hashtag matching: `#feed`, `#shop`, `#grab`, individually or in combination.
- [x] Confirmed recurring-event support requirement.
- [x] Researched Android's public recurrence-exception API and current AOSP implementation. A single-instance canceled exception is a distinct supported path; ordinary parent-event deletion removes all instances.
- [x] Recorded API evidence and exact safety constraints in DECISIONS.md and ARCHITECTURE.md.
- [x] Confirmed optional infrastructure selections; see DECISIONS.md.

## Not yet completed
- [ ] Verify the recurrence-exception path on Samsung Galaxy A17 SM-A176U / Android 17 and the user's calendar sync provider using a disposable recurring test series.
- [x] Create native Android test-only Safety Lab project (Java Activity; no third-party runtime dependencies).
- [ ] Implement read-only Calendar Provider query.
- [ ] Implement exact Notes hashtag matching and per-occurrence checklist.
- [ ] Implement deletion preview and explicit confirmation.
- [ ] Implement occurrence-only cancellation only after the Samsung device/sync safety gate passes.
- [ ] Add automated tests and GitHub Actions build/release workflow.
- [x] Build debug APK through GitHub Actions and publish a test release (v0.1.4 build in progress; 0.1.3 was superseded to ensure the exact release APK is attached from the same build job).\n- [ ] Install and physically test APK on Samsung Galaxy A17.
- [ ] Publish versioned GitHub Release APK and checksum.
- [ ] Complete independent review and required physical-device checks.

## Research conclusion and verification boundary
Android exposes `Events.CONTENT_EXCEPTION_URI` for recurrence exceptions. The AOSP CalendarProvider source has a single-instance exception path selected when exception values omit RRULE; it links a separate canceled exception to the original event using `ORIGINAL_INSTANCE_TIME` and `STATUS_CANCELED`. In contrast, deleting the parent event through `Events.CONTENT_URI` removes every instance and is prohibited. See:
- https://developer.android.com/reference/android/provider/CalendarContract.Events
- https://developer.android.com/reference/android/provider/CalendarContract.Instances
- https://android.googlesource.com/platform/packages/providers/CalendarProvider/+/refs/heads/main/src/com/android/providers/calendar/CalendarProvider2.java

This is source-level proof of the standard Android/AOSP mechanism, not proof of Samsung's exact provider build or the remote sync adapter. Those require a controlled physical-device test. No destructive operation is enabled or tested yet.

## Execution status
No app code, build, APK, calendar read, or calendar modification has been performed. The autonomous Pistolwhip'd Productions crew is not required for this project and is not deployed.

## Confirmed scope and safety
- Inspect the Notes field only.
- Match exact hashtags `#feed`, `#shop`, and `#grab`; combinations use comma+space.
- Each dated recurring occurrence is individually selectable. Checked means keep; unchecked means cancellation candidate.
- Preview and explicit confirmation are mandatory.
- Cancel only the approved occurrence(s) on the selected day using a single-instance recurrence exception.
- Never delete the parent recurring event or request a future-series split.
- Verify parent DTSTART/RRULE and adjacent occurrences remain unchanged after each operation.
- If Samsung provider or sync behavior cannot be proven safe, fail closed and do not cancel.
- Unrelated and untagged events remain untouched.

## Protocol history
The earlier kickoff note incorrectly deferred use of the global development protocols until the Pistolwhip'd Productions system existed. That was an error and is superseded: use current global protocols immediately. No changes have been made to the global protocol repository.


## Safety Lab 0.1.3 change
- Reset the in-memory and persisted parent-series identifiers when the user changes destination calendars.
- Make the selected-calendar lookup fail closed if the provider query fails; do not create a new test series unless the lookup completed successfully.
- Re-check the selected calendar before creation so a stale ID from the previous calendar cannot be mistaken for an existing series.


## Safety Lab 0.1.4 delivery change
- The release workflow uploads the exact APK binary from the same build job as a short-lived Actions artifact, avoiding a second debug-signing rebuild that would produce a different SHA-256.
- The release asset and artifact must be compared by SHA-256 before in-chat delivery.
