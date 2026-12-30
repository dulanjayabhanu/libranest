# Changelog

All notable changes to this project are documented in this file.
The format is based on [Keep a Changelog](https://keepachangelog.com/).

## [1.0] - 2026-12-30

### Added
- Multi-module Maven structure (core, EJB, web and EAR).
- Member registration, login and status management.
- Catalogue search and management.
- Reservations, borrowing, returns and reading history.
- Library announcements.
- Custom tags, tag files, front controller and authentication filter.
- Payara Server setup with Docker Compose.
- README, security policy and MIT licence.

### Changed
- Redesigned the user interface.
- Renamed the base package and groupId to `lk.dulanjaya.app`.

### Fixed
- Corrected the reservation cancel action so it matches the loan status.
