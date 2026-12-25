# Project Overview

## Outcome
A small, native Android utility that reads events already synchronized to the device's Android Calendar Provider and helps the user retain or remove today's food-planning entries while continuing to use Samsung Calendar.

## Confirmed user workflow
1. A daily reminder asks which food-planning activities are intended for the day: `feed`, `shop`, and/or `grab`.
2. Each marker appears in the Notes field of one or more calendar events.
3. The user checks individual event entries they intend to keep/do.
4. Unchecked matching entries are presented as deletion candidates.
5. The user reviews the exact list and explicitly confirms deletion.
6. All events outside the matching set remain untouched.

The checkboxes are per event, not merely one checkbox per category. Multiple events can carry the same marker.

## Platform and constraints
- Device baseline: Samsung Galaxy A17, model SM-A176U, Android 17.
- Calendar UI: Samsung Calendar.
- Calendar data access: Android Calendar Provider / `CalendarContract`.
- Implementation: native Kotlin Android app.
- No Termux, Python, separate cloud calendar, or requirement to replace Samsung Calendar.
- APK distribution through GitHub Releases; build through GitHub Actions.
- No paid services, paid app dependencies, ads, or Google Play.

## Proposed initial feature set
- Read today's event instances from the Calendar Provider.
- Display event title, start/end time, calendar name, and Notes/Description.
- Identify supported markers as standalone case-insensitive tokens: `feed`, `shop`, `grab`.
- Display each matching event as an individually selectable row.
- Default all matching rows to checked (keep).
- Provide a deletion preview showing exact event title/time/calendar before commit.
- Require explicit confirmation.
- Record operation outcome locally and show partial failures clearly.
- Never modify events that do not match the marker rules.

## Non-goals for initial milestone
- Replacing Samsung Calendar.
- Cloud synchronization or server-side calendar storage.
- ChatGPT directly reading the phone's calendar.
- Automatic background deletion without user review.
- Editing unrelated events or creating new calendar events.
- Modifying recurring series until occurrence-only deletion behavior is proven safe.
- Integrating the ChatGPT reminder with the app via an assumed unsupported deep link or connector.

## Open decisions
- Whether Notes must equal a marker or may contain other text with a standalone marker.
- Whether recurring event occurrences should be supported in the first release. Safe default: exclude them until occurrence-only deletion is tested.
- Whether the app should offer a same-day notification in addition to the existing ChatGPT reminder.
- Whether marker matching should include only the primary description field or also event title (proposed: description only).
