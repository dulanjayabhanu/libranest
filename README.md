# BookVerse Online Library Portal

A web-based library management portal built with JavaServer Pages and Jakarta EE.

## Overview

BookVerse is a digital library service whose catalogue, members, reservations, borrowing records, reading history and announcements were managed in independent systems. This portal brings those functions together in a single modular application.

## Features

| Role | Functions |
|---|---|
| Member | Register, search the catalogue, reserve items, cancel reservations, view borrowings, reading history and announcements |
| Librarian | Manage catalogue items and member status, issue or reject reservations, record returns, view reading history, manage announcements |

## Technology Stack

- Java 21 and Jakarta EE 11
- Servlets, JSP and Enterprise Beans
- Payara Server Community 7 running in Docker
- Maven
- HTML and CSS

## Architecture

| Module | Responsibility |
|---|---|
| `bookverse-core` | Model classes and service interfaces |
| `bookverse-ejb` | Session beans and in-memory data store |
| `bookverse-web` | Controller, filter, JSP views, custom tags and tag files |
| `bookverse-ear` | Packaging of the application for deployment |

### Design Patterns

- **Model-View-Controller:** separates data, presentation and request handling.
- **Front Controller:** `AppController` handles application requests under `/app`.
- **Intercepting Filter:** `AuthFilter` enforces login and role-based access.

### Web Components

- **Expression Language:** renders data using scoped attributes and implicit objects.
- **JavaBeans and Standard Actions:** bind and display data, and compose pages.
- **JSTL Core:** handles iteration, conditions and safe output without scriptlets.
- **Custom tags and tag files:** encapsulate role checks, due status, messages and panels.

## Getting Started

### Prerequisites

- JDK 21 or later
- Maven, or the Maven support in IntelliJ IDEA
- Docker Desktop

### Build and Run

```bash
mvn clean package
docker compose up --force-recreate
```

Open http://localhost:8080/bookverse/ once deployment has completed.

### Sample Accounts

| Role | Email | Password |
|---|---|---|
| Librarian | admin@gmail.com | admin123 |
| Member | sahan@gmail.com | sahan123 |

## Business Rules

- Librarian accounts are preloaded, and only members can register.
- The loan period is 14 days.
- A member can hold at most three active reservations and loans combined.
- Fines, payments, email notifications and online reading are out of scope.

## Limitations and Future Improvements

- Data is held in memory and is lost on restart. A database can be added for persistence.
- Passwords are stored in plain text and should be hashed.
- Forms do not yet have CSRF protection.
- A deactivated member remains logged in until logging out.
- Automated tests can be added alongside manual testing.