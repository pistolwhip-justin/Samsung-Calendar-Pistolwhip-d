# Security and Privacy

## Data handling
- Calendar events and descriptions are personal data.
- Read and write only through Android's public Calendar Provider.
- Do not upload calendar data, event titles, descriptions, calendar names, or identifiers.
- Do not add analytics or advertising SDKs.
- Local operation logs should minimize retained data and avoid copying event descriptions.

## Permissions
- Request READ_CALENDAR at point of need with a clear explanation.
- Request WRITE_CALENDAR only when the user initiates the confirmed deletion workflow.
- Handle denial and revocation without bypass attempts.
- Never use Accessibility automation, private Samsung databases, root, or undocumented APIs to modify calendar data.

## Destructive action safety
- Scan and preview are read-only.
- Explicit confirmation is mandatory.
- Revalidate the candidate immediately before mutation.
- Restrict mutations to the exact event IDs/instances approved in preview.
- Recurring series require special handling and remain excluded until tested.
- Do not perform background or unattended deletion.

## Build and supply chain
- Pin build dependencies where practical.
- Use GitHub Actions with minimal permissions.
- Do not expose signing keys in repository files or logs.
- Release only reviewed commits with test evidence.
