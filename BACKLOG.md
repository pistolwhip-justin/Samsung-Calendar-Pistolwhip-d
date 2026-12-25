# Backlog

| ID | Priority | Item | Status |
|---|---|---|---|
| SC-001 | P0 | Implement exact Notes-only hashtag matcher for `#feed`, `#shop`, and `#grab` | Confirmed / queued |
| SC-002 | P0 | Prove occurrence-only recurring-event deletion with public Calendar Provider APIs and target Samsung provider | Required technical validation |
| SC-003 | P0 | Create native Kotlin Android project | Queued |
| SC-004 | P0 | Query dated Calendar Provider instances for the selected day | Queued |
| SC-005 | P0 | Display each matching occurrence independently | Queued |
| SC-006 | P0 | Per-occurrence keep selection and exact deletion preview | Queued |
| SC-007 | P0 | Explicit confirmation and safe occurrence-only deletion executor | Blocked by SC-002 |
| SC-008 | P1 | GitHub Actions build and release workflow | Queued |
| SC-009 | P1 | Unit, instrumentation, and physical-device tests | Queued |
| SC-010 | P1 | Independent review and security/privacy review | Queued |

## Definition of ready
A task has a bounded scope, dependencies, expected artifacts, acceptance criteria and evidence requirements. No destructive implementation proceeds without a tested preview/confirmation boundary and proof that the provider operation is scoped to the exact dated occurrence.