# Architecture

## Overview
A local-first Android companion app reads and modifies the Android Calendar Provider used by Samsung Calendar. Samsung Calendar remains the primary calendar interface.

## Components
- **Android UI:** today's matching-event list, per-occurrence keep checkboxes, deletion preview, confirmation and result summary.
- **Calendar repository:** queries calendar metadata and dated event instances using public `CalendarContract` APIs.
- **Notes matcher:** reads only the event Notes/Description field and matches the exact supported hashtag tokens `#feed`, `#shop`, and `#grab`.
- **Occurrence identity resolver:** resolves each displayed dated instance to the parent event ID and original instance start timestamp.
- **Deletion planner:** computes the exact dated occurrences that are unchecked and eligible for cancellation.
- **Exception writer:** inserts a single-instance canceled recurrence exception through `Events.CONTENT_EXCEPTION_URI`; never deletes the recurring parent event.
- **Local operation log:** records timestamp, non-content operation identifiers, action result and app version without uploading calendar content.

## Matching contract
- Notes is the only field inspected for matching.
- Supported tokens are exactly `#feed`, `#shop`, and `#grab`.
- Notes may contain one token or any combination of the three; multiple tokens use comma+space separators.
- Do not match title, location, attendee, or other fields.
- Do not treat untagged events as candidates.

## Data flow
1. Request runtime calendar permissions with clear explanation.
2. Query dated event instances for the selected local calendar day.
3. Resolve each instance to its parent event row and exact original instance start timestamp; retrieve Notes from the parent event without losing occurrence identity.
4. Match supported hashtags in Notes.
5. Render each matching occurrence individually; checked means keep.
6. Build an immutable preview identifying the exact date/time and parent series for every unchecked candidate.
7. User explicitly confirms.
8. Revalidate the occurrence, parent ID, original start timestamp, and any existing exception immediately before mutation.
9. Insert a single-instance canceled recurrence exception using the parent's ID in `Events.CONTENT_EXCEPTION_URI`, `ORIGINAL_INSTANCE_TIME` set to the exact original occurrence start, and `STATUS_CANCELED`. Do not include an RRULE in the exception values.
10. Re-query and verify the canceled occurrence is absent while adjacent occurrences and parent recurrence metadata remain unchanged.
11. Report success or failure per occurrence.

## Calendar access and API evidence
Use Android's public `CalendarContract` APIs, not Samsung-private databases or undocumented Samsung interfaces. Read access requires `READ_CALENDAR`; writes require `WRITE_CALENDAR`. See:
- [Calendar Provider overview](https://developer.android.com/identity/providers/calendar-provider)
- [CalendarContract.Events — CONTENT_EXCEPTION_URI and ordinary delete semantics](https://developer.android.com/reference/android/provider/CalendarContract.Events)
- [CalendarContract.Instances](https://developer.android.com/reference/android/provider/CalendarContract.Instances)
- [AOSP CalendarProvider2 single-instance exception implementation](https://android.googlesource.com/platform/packages/providers/CalendarProvider/+/refs/heads/main/src/com/android/providers/calendar/CalendarProvider2.java)

The API distinguishes a single-instance exception from a split of the series into "this and all future" events. The latter is not permitted for this project. Ordinary deletion of the recurring parent removes all instances and is prohibited.

## Safety invariants
- No writes during scan or preview.
- No cancellation without explicit user confirmation.
- Only exact supported hashtags in Notes make an occurrence eligible.
- Checked occurrences are never canceled.
- Untagged events and unrelated occurrences are never updated or canceled.
- Never call ordinary delete on the recurring parent event.
- Exception values must not contain RRULE/RDATE or any request to split future occurrences.
- Revalidate every candidate immediately before mutation.
- Detect an already-existing exception before attempting insertion.
- Verify the target occurrence is gone and adjacent occurrences plus parent DTSTART/RRULE remain unchanged.
- If the target provider rejects the documented exception contract, or post-write verification fails, fail closed and stop further writes.
- Permission denial or provider errors fail closed.
- No calendar content leaves the device.

## Verification boundary
The API mechanism is source-verified against Android documentation and AOSP. This does **not** yet prove that Samsung's Calendar Provider build on the Galaxy A17 or the specific calendar account's remote sync backend honors it identically. A physical-device test with a disposable recurring series is mandatory before enabling the destructive action in production.

## Integration boundary
The ChatGPT daily reminder is a separate conversational reminder. It does not currently read local Android calendar data, launch this app, or transmit selections to it. The app's own checklist is the authoritative interface for selecting individual occurrences. Any future bridge must be explicitly designed and supported rather than assumed.
