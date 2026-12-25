# Acceptance Tests

## Read-only scan
- [ ] App requests READ_CALENDAR only when the scan feature is used.
- [ ] Today's range uses device-local midnight to next local midnight.
- [ ] Events spanning midnight are handled consistently.
- [ ] All-day events are handled consistently and do not crash the scan.
- [ ] The matcher reads Notes/Description only.
- [ ] Exact hashtag `#feed` matches.
- [ ] Exact hashtag `#shop` matches.
- [ ] Exact hashtag `#grab` matches.
- [ ] Any supported combination (for example, `#feed, #shop`) matches.
- [ ] Unsupported hashtags and text without an exact supported token do not match.
- [ ] Event title, location, attendees, and other fields are never used for marker matching.
- [ ] Multiple matching recurring occurrences are shown as separate rows.
- [ ] Events without supported hashtags in Notes never appear as deletion candidates.
- [ ] Permission denial produces a useful explanation and no mutation.

## Selection and preview
- [ ] Every dated occurrence has an individual checkbox.
- [ ] Default checked state means keep.
- [ ] Unchecking one occurrence affects only that occurrence.
- [ ] Preview lists exact title, date, time and calendar for every proposed cancellation.
- [ ] Returning from preview does not silently change selections.
- [ ] Cancel performs zero writes.

## Occurrence-only cancellation — AOSP contract and target-device proof
- [ ] Query exact target row from Instances and retain parent event ID + original instance BEGIN timestamp.
- [ ] Construct single-instance exception URI by appending the parent event ID to Events.CONTENT_EXCEPTION_URI.
- [ ] Insert an exception with ORIGINAL_INSTANCE_TIME equal to the original occurrence start and STATUS_CANCELED.
- [ ] Do not include RRULE/RDATE in the exception values; do not request "this and all future".
- [ ] Never call delete() on the recurring parent row in Events.CONTENT_URI.
- [ ] Handle an occurrence that is the first instance in the series; confirm parent DTSTART/RRULE and later occurrences remain unchanged.
- [ ] Handle a middle occurrence; confirm earlier/later occurrences remain unchanged.
- [ ] Handle a final occurrence; confirm earlier occurrences and series metadata remain unchanged.
- [ ] Existing exception for same parent + original start is detected; no duplicate is inserted.
- [ ] A previously modified/moved occurrence is not accidentally canceled using its moved DTSTART; use original instance time.
- [ ] Multiple selected occurrences in one series are processed without changing other dates.
- [ ] After insertion, re-query: target occurrence is absent/canceled; parent DTSTART/RRULE and adjacent occurrences are unchanged.
- [ ] Sync to/from the event's account does not recreate the canceled occurrence or propagate cancellation to the whole series.
- [ ] Samsung Calendar UI reflects the single-occurrence cancellation.
- [ ] Failed operations are reported individually.
- [ ] If occurrence-only behavior cannot be proven, cancellation is disabled and the app fails closed.
- [ ] Provider errors fail closed.

## Privacy and release
- [ ] Calendar content is not transmitted off-device.
- [ ] No secrets or personal event content appear in logs.
- [ ] GitHub Actions builds the expected application ID and app label.
- [ ] APK installs alongside unrelated/original apps.
- [ ] Device smoke test on Samsung Galaxy A17 passes.
- [ ] GitHub Release includes versioned APK and SHA-256 checksum.


## Safety Lab v0.1.1 on-device procedure

1. Install `Samsung-Calendar-Pistolwhipd-Safety-Lab-0.1.1.apk` from the [v0.1.1 release](https://github.com/pistolwhip-justin/Samsung-Calendar-Pistolwhip-d/releases/tag/v0.1.1). This is a debug-signed test build.
2. Grant READ_CALENDAR and WRITE_CALENDAR when prompted.
3. Confirm the app can use the first writable calendar shown in its status output. The app creates only a uniquely titled disposable series (`PW SAFETY LAB TEST SERIES`); it does not scan, select, or modify pre-existing events.
4. Create the disposable 3-day daily series. Check that it appears in Samsung Calendar on three consecutive dates.
5. Individually test first, middle, and final occurrence cancellation. Each action has a confirmation dialog. After each, the app reports whether the target occurrence disappeared and how many of the three original occurrences remain.
6. Verify in Samsung Calendar that only the selected date is canceled and the other dates remain. Repeat after account synchronization and confirm the canceled date does not return and no other dates disappear.
7. After testing, manually delete the entire uniquely titled disposable test series in Samsung Calendar.

The app's status report is local-provider evidence only. Samsung Calendar UI and account-sync behavior remain physical-device acceptance tests; no production deletion is enabled by this test harness.


## Safety Lab 0.1.2 regression checks

- [ ] App presents all visible writable calendars and requires an explicit destination selection.
- [ ] Confirm the selected destination is Samsung account > Samsung Calendar, not My phone.
- [ ] Existing `PW SAFETY LAB TEST SERIES` entries are detected; the app does not create a duplicate in another calendar.
- [ ] Create the test series in the selected Samsung account calendar and confirm it appears under that calendar in Samsung Calendar.
- [ ] Leave the app, return to Samsung Calendar, then reopen the test app; selected calendar, parent event ID, and all three occurrence dates are restored.
- [ ] Delete one occurrence; the exact target disappears from the Samsung Calendar view while the other two dates and parent recurrence remain.
- [ ] Reopen the app after the operation; the state is restored and the same target is still reported absent.
- [ ] Repeat after Samsung account sync; verify no deleted date returns and no other occurrence is removed.
- [ ] If the provider accepts the exception write but the target remains visible, report failure and do not claim deletion.

The user-facing operation is called deletion. Android's standard recurrence model may retain a cancellation exception record internally to suppress one generated occurrence; physically deleting that marker would restore the occurrence. Samsung's on-device behavior remains unverified until these checks pass.


## Safety Lab 0.1.3 calendar-switch regression
- [ ] Select My phone, then select Samsung account > Samsung Calendar; the old phone-calendar parent ID is cleared.
- [ ] If no test series exists in the newly selected Samsung calendar, the app allows creating a new one there rather than claiming the phone-calendar series is already loaded.
- [ ] If the selected-calendar query fails, creation is blocked; no duplicate series is created.
- [ ] Switching back to the original calendar restores only that calendar's matching test series.


## Safety Lab 0.1.4 release handoff
- [ ] GitHub Actions artifact contains the exact APK file also uploaded to the GitHub Release, from the same build output.
- [ ] Downloaded in-chat attachment SHA-256 equals the published release asset digest.
