# Backlog

| ID | Priority | Item | Status |
|---|---|---|---|
| SC-001 | P0 | Implement exact Notes-only hashtag matcher for `#feed`, `#shop`, and `#grab` | Confirmed / queued |
| SC-002 | P0 | Validate documented single-instance exception insertion against Samsung Calendar Provider and calendar sync on A17 | Device validation required; AOSP mechanism source-verified |
| SC-003 | P0 | Create native Kotlin Android project | Queued |
| SC-004 | P0 | Query dated Calendar Provider instances and resolve parent event + original start timestamp | Queued |
| SC-005 | P0 | Display each matching occurrence independently | Queued |
| SC-006 | P0 | Per-occurrence keep selection and exact cancellation preview | Queued |
| SC-007 | P0 | Insert single-instance canceled exception; verify target absent and parent/neighbor occurrences unchanged | Blocked by SC-002 |
| SC-008 | P1 | GitHub Actions build and release workflow | Queued |
| SC-009 | P1 | Unit, instrumentation, and physical-device tests | Queued |
| SC-010 | P1 | Independent review and security/privacy review | Queued |

## Definition of ready
A task has a bounded scope, dependencies, expected artifacts, acceptance criteria and evidence requirements. No destructive implementation proceeds without a tested preview/confirmation boundary and proof that the provider operation is scoped to the exact dated occurrence.