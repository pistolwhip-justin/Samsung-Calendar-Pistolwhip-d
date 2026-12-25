# Architecture

## Overview
A local-first Android companion app reads and modifies the Android Calendar Provider used by Samsung Calendar. Samsung Calendar remains the primary calendar interface.

## Components
- **Android UI:** today's matching-event list, per-occurrence keep checkboxes, deletion preview, confirmation and result summary.
- **Calendar repository:** queries calendar metadata and dated event instances using public `CalendarContract` APIs.
- **Notes matcher:** reads only the event Notes/Description field and matches the exact supported hashtag tokens `#feed`, `#shop`, and `#grab`.
- **Occurrence identity resolver:** resolves each displayed dated instance to the exact recurring-event occurrence that the provider can safely modify.
- **Deletion planner:** computes the exact dated occurrences that are unchecked and eligible for deletion.
- **Deletion executor:** performs only the confirmed occurrence-scoped operation and reports affected rows/errors.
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
3. Resolve recurring instance identity and retrieve the parent event's Notes field without losing occurrence identity.
4. Match supported hashtags in Notes.
5. Render each matching occurrence individually; checked means keep.
6. Build an immutable preview identifying the exact date/time and event occurrence for every unchecked candidate.
7. User explicitly confirms.
8. Revalidate each occurrence and its parent-series relationship immediately before mutation.
9. Apply a provider-supported occurrence-only cancellation/deletion operation; verify the series and adjacent occurrences remain intact.
10. Report success or failure per occurrence.

## Calendar access
Use Android's public `CalendarContract` APIs, not Samsung-private databases or undocumented Samsung interfaces. Read access requires `READ_CALENDAR`; writes/deletes require `WRITE_CALENDAR`. See the official [Calendar Provider overview](https://developer.android.com/identity/providers/calendar-provider).

## Safety invariants
- No writes during scan or preview.
- No deletion without explicit user confirmation.
- Only exact supported hashtags in Notes make an occurrence eligible.
- Checked occurrences are never deleted.
- Untagged events and unrelated occurrences are never updated or deleted.
- A deletion operation must be scoped to one dated occurrence, never the recurring series.
- Revalidate every candidate immediately before mutation.
- If occurrence-only behavior cannot be proven for the target provider/API path, fail closed and perform no deletion.
- Permission denial or provider errors fail closed.
- No calendar content leaves the device.

## Integration boundary
The ChatGPT daily reminder is a separate conversational reminder. It does not currently read local Android calendar data, launch this app, or transmit selections to it. The app's own checklist is the authoritative interface for selecting individual occurrences. Any future bridge must be explicitly designed and supported rather than assumed.
