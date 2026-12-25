# Acceptance Tests

## Read-only scan
- [ ] App requests READ_CALENDAR only when the scan feature is used.
- [ ] Today's range uses device-local midnight to next local midnight.
- [ ] Events spanning midnight are handled consistently.
- [ ] All-day events are handled consistently and do not crash the scan.
- [ ] Description/Notes marker matching is case-insensitive.
- [ ] Multiple matching events are shown as separate rows.
- [ ] Events without supported markers never appear as deletion candidates.
- [ ] Permission denial produces a useful explanation and no mutation.

## Selection and preview
- [ ] Every candidate has an individual checkbox.
- [ ] Default checked state means keep.
- [ ] Unchecking one event affects only that event.
- [ ] Preview lists exact title, time and calendar for every proposed deletion.
- [ ] Returning from preview does not silently change selections.
- [ ] Cancel performs zero writes.

## Deletion
- [ ] Write permission is requested only when user attempts confirmed deletion.
- [ ] No deletion occurs before explicit confirmation.
- [ ] Candidates are revalidated immediately before deletion.
- [ ] Checked events remain.
- [ ] Unrelated events remain.
- [ ] Failed operations are reported individually.
- [ ] Recurring events are excluded until occurrence-safe support is validated.
- [ ] Provider errors fail closed.

## Privacy and release
- [ ] Calendar content is not transmitted off-device.
- [ ] No secrets or personal event content appear in logs.
- [ ] GitHub Actions builds the expected application ID and app label.
- [ ] APK installs alongside unrelated/original apps.
- [ ] Device smoke test on Samsung Galaxy A17 passes.
- [ ] GitHub Release includes versioned APK and SHA-256 checksum.
