# Project Overview

## Outcome
A small, native Android utility that reads events already synchronized to the device's Android Calendar Provider and helps the user retain or remove today's food-planning occurrences while continuing to use Samsung Calendar.

## Confirmed user workflow
1. A daily reminder asks which food-planning activities are intended for the day: `#feed`, `#shop`, and/or `#grab`.
2. One or any combination of these exact hashtags appears in the Notes field of recurring calendar events; multiple values are separated by comma+space.
3. The app reads Notes only and lists each matching occurrence scheduled for the selected day.
4. The user checks individual occurrences they intend to keep/do.
5. Unchecked matching occurrences are presented as deletion candidates.
6. The user reviews the exact occurrence dates/times and explicitly confirms deletion.
7. Only those unchecked occurrences on that day are deleted/canceled. The recurring series and all other dates remain intact.

The checkboxes are per dated occurrence, not merely per category or recurring series. Multiple occurrences can carry the same marker.

## Platform and constraints
- Device baseline: Samsung Galaxy A17, model SM-A176U, Android 17.
- Calendar UI: Samsung Calendar.
- Calendar data access: Android Calendar Provider / `CalendarContract`.
- Implementation: native Kotlin Android app.
- No Termux, Python, separate cloud calendar, or requirement to replace Samsung Calendar.
- APK distribution through GitHub Releases; build through GitHub Actions.
- No paid services, paid app dependencies, ads, or Google Play.
- No calendar content uploaded to a cloud backend.

## Confirmed initial feature set
- Read event instances for the selected local calendar day.
- Display event title, start/end time, calendar name, and Notes for review.
- Match only exact hashtags `#feed`, `#shop`, and `#grab` in Notes.
- Support one hashtag or any combination, separated by comma+space.
- Do not inspect title, location, or other fields for marker matching.
- Display each matching dated occurrence as an individually selectable row.
- Default all matching rows to checked (keep).
- Provide a deletion preview showing exact event title/date/time/calendar.
- Require explicit confirmation.
- Delete/cancel only the selected dated occurrences; never alter the recurring series or other dates.
- Record operation outcome locally and show partial failures clearly.
- Fail closed if occurrence-only deletion cannot be safely guaranteed.

## Non-goals
- Replacing Samsung Calendar.
- Cloud synchronization or server-side calendar storage.
- ChatGPT directly reading the phone's calendar.
- Automatic background deletion without user review.
- Editing unrelated events or creating new calendar events.
- Deleting or modifying recurring series.
- Integrating the ChatGPT reminder with the app via an assumed unsupported deep link or connector.
- ProjectV2, resource planning, decision-history/knowledge-management tooling, formal phase-plan tooling, or research provenance systems.

## Remaining technical validation
- Prove the correct public Calendar Provider operation for canceling/deleting a single occurrence while preserving its recurring series and all other occurrences.
- Verify behavior against the Calendar Provider used by Samsung Calendar on the target A17.
- Verify timezone/day-boundary handling, exceptions, and provider synchronization behavior.
- Decide whether the app should offer a same-day notification in addition to the existing ChatGPT reminder (not required for the initial workflow).
