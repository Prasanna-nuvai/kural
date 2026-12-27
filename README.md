# Kural (குரல்)

**Kural** means "voice" in Tamil. It is a complaint tracker for colleges: students
report a problem on campus, staff work on it, and everyone can follow the progress.

## Why Kural?

Picture this example. The fan in a hostel room stops working in April. A student writes
it in the complaint notebook at the warden's desk. A week later the fan is still broken.
Did anyone read the note? Was an electrician called? The student can only ask again,
and the warden has to search through old pages to answer.

The hard part is often not the repair. It is that nobody can see what is happening.

With Kural, the same complaint looks like this:

| Step | What the student sees |
|---|---|
| The student reports the fan | **Open** |
| Staff call the electrician | **In progress**: "Electrician is coming on Tuesday" |
| The fan is replaced | **Resolved**: "New fan fitted" |
| It breaks again | Staff reopen the same complaint, with its full history |

That idea shapes the code: staff cannot change a status without writing a note, a
complaint cannot jump from Open to Resolved, and students can see only their own complaints.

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

## Project structure

```
kural/
├── docs/                      Detailed documents
├── src/main/java/.../kural/
│   ├── account/               Accounts, registration and login lookup
│   ├── complaint/             Complaints, status rules and their pages
│   ├── api/                   JSON API
│   ├── web/                   Data shared by all pages
│   └── config/                Security rules and first staff account
├── src/main/resources/
│   ├── templates/             HTML pages (Thymeleaf)
│   ├── static/css/            Styles
│   └── application.properties Settings
├── src/test/java/             Tests
└── pom.xml                    Libraries and build settings
```

## Documents

- [Architecture](docs/ARCHITECTURE.md): how the parts work together, and why
- [API](docs/API.md): the JSON endpoints, with examples

## Credits

Maintained by Prasanna S M.
