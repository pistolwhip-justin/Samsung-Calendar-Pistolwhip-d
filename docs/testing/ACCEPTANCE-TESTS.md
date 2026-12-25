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
- [ ] Preview lists exact title, date, time and calendar for every proposed deletion.
- [ ] Returning from preview does not silently change selections.
- [ ] Cancel performs zero writes.

## Occurrence-only deletion
- [ ] Write permission is requested only when user attempts confirmed deletion.
- [ ] No deletion occurs before explicit confirmation.
- [ ] Candidates are revalidated immediately before deletion.
- [ ] Checked occurrences remain.
- [ ] Unrelated and untagged events remain.
- [ ] Deleting one occurrence leaves the recurring series definition intact.
- [ ] Deleting one occurrence leaves earlier and later occurrences intact.
- [ ] Deleting multiple unchecked occurrences affects only those exact dates.
- [ ] A previously modified/exception occurrence is handled safely.
- [ ] Provider sync does not propagate the deletion to the whole series.
- [ ] Failed operations are reported individually.
- [ ] If occurrence-only behavior cannot be proven, deletion is disabled and the app fails closed.
- [ ] Provider errors fail closed.

## Privacy and release
- [ ] Calendar content is not transmitted off-device.
- [ ] No secrets or personal event content appear in logs.
- [ ] GitHub Actions builds the expected application ID and app label.
- [ ] APK installs alongside unrelated/original apps.
- [ ] Device smoke test on Samsung Galaxy A17 passes.
- [ ] GitHub Release includes versioned APK and SHA-256 checksum.
