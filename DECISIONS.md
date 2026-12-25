# Decisions

| ID | Decision | Status |
|---|---|---|
| SC-D001 | Samsung Calendar remains the calendar UI. | Confirmed |
| SC-D002 | Native Kotlin Android companion; no Termux or Python. | Confirmed |
| SC-D003 | Device baseline Samsung Galaxy A17 SM-A176U / Android 17. | Confirmed |
| SC-D004 | Markers are `feed`, `shop`, `grab` in event Notes/Description. | Confirmed |
| SC-D005 | Selection is per event; checked means keep. | Confirmed |
| SC-D006 | Unchecked matching entries become deletion candidates. | Confirmed |
| SC-D007 | Show exact deletion preview and require explicit confirmation. | Safety requirement |
| SC-D008 | Only matching events may be touched; unrelated events remain untouched. | Confirmed |
| SC-D009 | No cloud calendar backend for initial local workflow. | Confirmed |
| SC-D010 | APK delivery through GitHub Releases; no Google Play. | Confirmed preference |
| SC-D011 | Recurring event instances excluded from deletion until occurrence-only behavior is proven safe. | Proposed safe default; confirm |
| SC-D012 | ChatGPT reminder does not currently integrate with local calendar/app. | Current platform boundary |
| SC-D013 | Follow global Development Protocols v1.1.7 immediately; Pistolwhip'd Productions infrastructure is not a prerequisite. | Confirmed |

## Pending project decisions
- Marker matching: standalone word anywhere in Notes, or Notes must equal the marker?
- Recurring events: exclude from first release, or require occurrence-only support before first release?

## Optional infrastructure
Selections have not yet been confirmed. Do not create optional systems until the user answers the initial project infrastructure choices in the project kickoff prompt. The formal phase plan and APK release process are already required by the user's requested development workflow and Android deliverable preference; other optional systems remain unselected.
