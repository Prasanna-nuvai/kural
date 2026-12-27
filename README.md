# Kural (குரல்)

**Kural** means "voice" in Tamil. It is a complaint tracker for colleges: students
report a problem on campus, staff work on it, and everyone can follow the progress.

## Features

- Students register, log in, raise complaints and see only their own.
- Staff see all complaints, filter them by status, and update them with a note.
- Every status change is saved in the complaint's history.
- A small read-only JSON API.

```
Open ──> In progress ──> Resolved
  │           │  ^───────────┘ (reopen)
  └──> Rejected <┘
```

## Built with

Java 17, Spring Boot 4.2 (Web MVC, Data JPA, Security, Validation), Thymeleaf, H2, Maven.

## Run

You need Java 17 or newer.

```bash
KURAL_STAFF_PASSWORD='choose-a-password' ./mvnw spring-boot:run
```

Open <http://localhost:8080>. Students can register on the site. The staff login is
`staff@kural.local` (change it with `KURAL_STAFF_EMAIL`) and the password you chose.
The password is only used the first time, when the account is created.

Run the tests with `./mvnw test`.

## API

Both endpoints need a logged-in session.

| Endpoint | Who | Result |
|---|---|---|
| `GET /api/complaints/mine` | Student | Their own complaints |
| `GET /api/complaints/summary` | Staff | Number of complaints in each status |

## Code layout

| Package | Purpose |
|---|---|
| `account` | Accounts, registration and login lookup |
| `complaint` | Complaints, status rules and web pages |
| `api` | JSON API |
| `config` | Security rules and the first staff account |

## Credits

Maintained by Prasanna S M.
