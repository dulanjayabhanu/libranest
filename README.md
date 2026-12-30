# BookVerse: Multi-Module Jakarta EE Sample

A simple online library portal that shows how to build a multi-module Jakarta EE application and run it on a Dockerized Payara Server.

## What You Can Learn

- Splitting an application into JAR, EJB, WAR and EAR modules
- Injecting local Enterprise Beans through interfaces
- Applying MVC, Front Controller and Intercepting Filter
- Building views with JSP, EL, JSTL, custom tags and tag files
- Deploying to Payara without installing it locally

## Technology Stack

- Java 21
- Jakarta EE 11
- Maven
- Payara Server Community 7
- Docker
- HTML, CSS and JavaScript.

## Architecture

| Module | Packaging | Responsibility |
|---|---|---|
| `bookverse-core` | JAR | Models and service interfaces |
| `bookverse-ejb` | EJB | Session beans and in-memory store |
| `bookverse-web` | WAR | Controller, filter, JSP views and tags |
| `bookverse-ear` | EAR | Packages the modules for deployment |

`web` and `ejb` both depend on `core`. The web module does not depend on the EJB classes; the container injects the implementation at runtime.

```text
Browser -> AuthFilter -> AppController -> service interface (core)
        -> session bean (ejb) -> LibraryStore (singleton)
AppController -> JSP view -> Browser
```

## Getting Started

You need JDK 21 or later, Maven and Docker.

```bash
mvn clean package
docker compose up --force-recreate
```

Open http://localhost:8080/bookverse/. Build before starting the container, because Compose mounts the generated EAR into Payara.

| Role | Email | Password |
|---|---|---|
| Librarian | admin@gmail.com | admin123 |
| Member | sahan@gmail.com | sahan123 |

## Limitations

This is a learning sample and is not production ready. See [SECURITY.md](SECURITY.md).

- Data is lost when the application restarts.
- Reservation checks span several bean calls and are not atomic.