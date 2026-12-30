# Security Policy

This project is an educational sample. Do not deploy it to a public server.

## Known Weaknesses

- Demo credentials are included and passwords are stored in plain text.
- There is no CSRF protection or login rate limiting.
- The session ID is not renewed after login.
- Deactivated users keep their active sessions.
- The Compose file publishes the application and admin ports without HTTPS.

## Reporting a Vulnerability

Please use the "Report a vulnerability" option in the repository's Security tab rather than opening a public issue.