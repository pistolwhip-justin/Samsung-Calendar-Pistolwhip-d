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
