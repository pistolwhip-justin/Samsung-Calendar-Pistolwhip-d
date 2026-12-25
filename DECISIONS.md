# Decisions

| ID | Decision | Status |
|---|---|---|
| SC-D001 | Samsung Calendar remains the calendar UI. | Confirmed |
| SC-D002 | Native Kotlin Android companion; no Termux or Python. | Confirmed |
| SC-D003 | Device baseline Samsung Galaxy A17 SM-A176U / Android 17. | Confirmed |
| SC-D004 | Match only the Notes field for the exact hashtags `#feed`, `#shop`, and `#grab`; one or any combination may be present, separated by comma+space. | Confirmed |
| SC-D005 | Selection is per event occurrence; checked means keep. | Confirmed |
| SC-D006 | Unchecked matching occurrences become deletion candidates for the selected day only. | Confirmed |
| SC-D007 | Show exact deletion preview and require explicit confirmation. | Safety requirement |
| SC-D008 | Only matching occurrences may be touched; unrelated events and other dates remain untouched. | Confirmed |
| SC-D009 | No cloud calendar backend for initial local workflow. | Confirmed |
| SC-D010 | APK delivery through GitHub Releases; no Google Play. | Confirmed preference |
| SC-D011 | Recurring events are supported; cancel only the selected occurrence through a recurrence exception. Never delete the parent series event. | Confirmed; AOSP API path identified, Samsung device validation pending |
| SC-D012 | ChatGPT reminder does not currently integrate with local calendar/app. | Current platform boundary |
| SC-D013 | Follow global Development Protocols v1.1.7 immediately; Pistolwhip'd Productions infrastructure is not a prerequisite. | Confirmed |
| SC-D014 | Use the public CalendarContract recurrence-exception insertion path for a single-instance cancellation, not Events.CONTENT_URI deletion and not a future-series split. | Source-verified against AOSP; target-device verification pending |

## Optional infrastructure selections

| Infrastructure | Selection |
|---|---|
| GitHub Projects / ProjectV2 board | No |
| Resource Planning | No |
| Knowledge Management & Decision Traceability | No |
| Formal Phase-Based Development Plan | No |
| Research / Data Provenance | No |
| Formal Testing / Validation Plan | Yes |
| Deployment / Release Management | Yes |
| Public Documentation / Knowledge Vault | Yes |
| Security / Privacy Documentation | Yes |

## Confirmed matching contract

- Inspect the event **Notes** field only (Android Calendar Provider's event description field).
- Match only the exact supported hashtag tokens: `#feed`, `#shop`, `#grab`.
- Notes may contain one token or any combination of the three.
- When multiple tokens are present, they are separated by comma followed by one space (for example, `#feed, #shop`).
- Do not match event titles, locations, attendee fields, or other event metadata.
- Events with no supported hashtag in Notes are out of scope.

## Recurring-event cancellation research (2026-12-25)

**Finding:** Android's public CalendarContract and the current AOSP CalendarProvider implementation expose a distinct path for single-occurrence recurrence exceptions. The correct operation is a cancellation exception, not a direct delete of the recurring parent event.

Evidence:
- Android documents `Events.CONTENT_EXCEPTION_URI`; inserting requires the original event ID appended to the URI. It also documents the exception identity fields and the `STATUS_CANCELED` value.
  - https://developer.android.com/reference/android/provider/CalendarContract.Events#CONTENT_EXCEPTION_URI
  - https://developer.android.com/reference/android/provider/CalendarContract.EventsColumns#ORIGINAL_INSTANCE_TIME
- Android documents that deleting a recurring event through the ordinary Events URI removes all instances. That path is prohibited for this app.
  - https://developer.android.com/reference/android/provider/CalendarContract.Events
- AOSP `CalendarProvider2.handleInsertException` explicitly distinguishes a single-instance exception from a "this and all future events" split based on whether the supplied exception values contain an RRULE. The single-instance path creates a separate exception row linked to the original event; the parent recurrence rule is not split. A canceled status is accepted for the exception.
  - https://android.googlesource.com/platform/packages/providers/CalendarProvider/+/refs/heads/main/src/com/android/providers/calendar/CalendarProvider2.java
- AOSP's ordinary app insert path marks the exception dirty for synchronization; this is not a sync-adapter-only API.

Implementation constraints:
- Query the exact dated occurrence from `CalendarContract.Instances`; retain its parent event ID and exact original occurrence start timestamp.
- Insert a single-instance cancellation exception at `Events.CONTENT_EXCEPTION_URI` with the parent event ID appended and `Events.ORIGINAL_INSTANCE_TIME` set to the occurrence's original start time and `Events.STATUS` set to `Events.STATUS_CANCELED`.
- Do not include an RRULE in the exception values; that selects the separate "this and all future" behavior and can split the series.
- Do not call delete on the parent row in `Events.CONTENT_URI`.
- Do not use `CALLER_IS_SYNCADAPTER`; the app must use ordinary app permissions and provider sync handling.
- Before inserting, query for an existing exception for that parent + original instance time to avoid duplicate exception rows.
- Re-query after insertion and verify the target occurrence is absent/canceled while earlier/later occurrences remain and the parent RRULE/DTSTART are unchanged.
- Only proceed on calendar rows where the app has edit permission and the provider accepts this public contract.
- Samsung's exact provider and the source calendar's sync backend still require physical-device validation. Public Android documentation and AOSP code do not prove that Samsung's shipped provider or every remote sync adapter behaves identically. Do not enable destructive functionality until the A17 test gate passes.

## Confirmed recurring-event deletion contract

All relevant entries are recurring events. If an occurrence is unchecked and deletion is confirmed, only that occurrence on the selected day may be removed from the calendar view by creating a canceled recurrence exception. The recurring series definition and every occurrence on every other date must remain unchanged. This is logically an occurrence cancellation/tombstone, not physical deletion of the parent's series row.
