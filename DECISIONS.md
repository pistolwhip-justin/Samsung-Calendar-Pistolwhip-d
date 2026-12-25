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
| SC-D011 | Recurring events are supported; deletion must cancel/delete only the selected date's occurrence and must never delete or alter the recurring series or other occurrences. | Confirmed |
| SC-D012 | ChatGPT reminder does not currently integrate with local calendar/app. | Current platform boundary |
| SC-D013 | Follow global Development Protocols v1.1.7 immediately; Pistolwhip'd Productions infrastructure is not a prerequisite. | Confirmed |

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

## Confirmed recurring-event deletion contract

All relevant entries are recurring events. If an occurrence is unchecked and deletion is confirmed, only that occurrence on the selected day may be removed/canceled. The recurring series definition and every occurrence on every other date must remain unchanged. The implementation must prove occurrence-only behavior with tests before enabling writes; if the provider cannot safely guarantee it, fail closed and do not delete.

## Optional infrastructure

Only the selections marked Yes above are in scope. Public documentation lives in the repository unless a separate knowledge-vault platform is explicitly approved. Formal phase-plan tooling, ProjectV2, resource planning, and decision-history/knowledge-management systems are not to be added.
