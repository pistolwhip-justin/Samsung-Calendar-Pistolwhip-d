# Architecture

## Overview
A local-first Android companion app reads and modifies the Android Calendar Provider used by Samsung Calendar. Samsung Calendar remains the primary calendar interface.

## Components
- **Android UI:** today's matching-event list, per-event keep checkboxes, deletion preview, confirmation and result summary.
- **Calendar repository:** queries calendar metadata and event instances using `CalendarContract`.
- **Marker matcher:** normalizes the event description and identifies standalone `feed`, `shop`, and `grab` tokens.
- **Deletion planner:** computes the exact event IDs/instances that are unchecked and eligible for deletion.
- **Deletion executor:** performs only the confirmed operations and reports affected row counts/errors.
- **Local operation log:** records timestamp, event identifiers, action result and app version without uploading calendar content.

## Data flow
1. Request runtime calendar permissions with clear explanation.
2. Query today's event instances using local device time boundaries.
3. Join instance/event/calendar metadata as needed.
4. Match markers in the event description (Notes).
5. Render matching events individually; checked means keep.
6. Build immutable preview of unchecked candidates.
7. User confirms.
8. Revalidate candidates immediately before deletion to avoid acting on stale list state.
9. Execute safe deletions and display result.

## Calendar access
Use Android's public `CalendarContract` APIs, not Samsung-private databases or undocumented Samsung interfaces. Read access requires `READ_CALENDAR`; writes/deletes require `WRITE_CALENDAR`. See the official [Calendar Provider overview](https://developer.android.com/identity/providers/calendar-provider).

## Safety invariants
- No writes during scan or preview.
- No deletion without explicit user confirmation.
- Only events with a supported marker in Notes are eligible.
- Checked events are never deleted.
- Unrelated events are never updated or deleted.
- Revalidate each candidate before mutation.
- Recurring events are excluded until occurrence-specific deletion has been implemented and tested.
- Permission denial or provider errors fail closed.
- No calendar content leaves the device.

## Integration boundary
The ChatGPT daily reminder is a separate conversational reminder. It does not currently read local Android calendar data, launch this app, or transmit selections to it. The app's own checklist is the authoritative interface for selecting individual calendar events. Any future bridge must be explicitly designed and supported rather than assumed.
