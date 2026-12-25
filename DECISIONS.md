# Decisions

| ID | Decision | Status |
|---|---|---|
| SC-D001 | Samsung Calendar remains the calendar UI. | Confirmed |
| SC-D002 | Native Kotlin Android companion; no Termux or Python. | Confirmed |
| SC-D003 | Device baseline Samsung Galaxy A17 SM-A176U / Android 17. | Confirmed |
| SC-D004 | Markers are `feed`, `shop`, `grab` in event Notes/Description. | Confirmed |
| SC-D005 | Selection is per event, not just per category. | Interpreted from user workflow; confirm if incorrect |
| SC-D006 | Checked means keep; unchecked matching entries are deletion candidates. | Confirmed |
| SC-D007 | Show exact deletion preview and require explicit confirmation. | Safety default |
| SC-D008 | Only matching events may be touched; unrelated events remain untouched. | Confirmed |
| SC-D009 | No cloud calendar backend for initial local workflow. | Confirmed |
| SC-D010 | APK delivery through GitHub Releases; no Google Play. | Confirmed preference |
| SC-D011 | Recurring event instances excluded until occurrence-only deletion is proven safe. | Proposed safe default |
| SC-D012 | ChatGPT reminder does not currently integrate with local calendar/app. | Confirmed platform boundary |
| SC-D013 | Do not import legacy development protocols until separate refinement and explicit approval. | Confirmed |

## Pending user decisions
- Marker match: description must equal marker, or standalone token anywhere in description?
- Recurring entries: exclude them from the first release, or wait for occurrence-only support?
- Add an app-native reminder, or rely on the separate ChatGPT reminder plus opening the app?
