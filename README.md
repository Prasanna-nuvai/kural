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

Java 17, Spring Boot 4.2 (Web MVC, Data JPA, Security, Validation), Thymeleaf, Flyway,
PostgreSQL, H2, Maven, Docker, Nginx.

## Run

```bash
./scripts/setup.sh       # checks your tools and creates .env with random passwords
./scripts/run.sh dev     # one copy, H2 database, needs Java 17 or newer
./scripts/run.sh docker  # two copies, PostgreSQL and a load balancer, needs Docker
```

Open <http://localhost:8080>. Students can register on the site. The staff email and
password are in the `.env` file. See [Setup](docs/SETUP.md) for versions and help.

## Project structure

```
kural/
├── docs/                      Detailed documents
├── scripts/                   Setup and run scripts
├── deploy/                    Load balancer settings
├── src/main/java/.../kural/
│   ├── account/               Accounts, registration and login lookup
│   ├── complaint/             Complaints, status rules and their pages
│   ├── api/                   JSON API
│   ├── web/                   Data shared by all pages
│   └── config/                Security rules and first staff account
├── src/main/resources/
│   ├── templates/             HTML pages (Thymeleaf)
│   ├── static/css/            Styles
│   ├── db/migration/          PostgreSQL tables (Flyway)
│   ├── application.properties Settings for development
│   └── application-prod.properties  Settings for production
├── src/test/java/             Tests
├── Dockerfile                 How to build the app image
├── compose.yaml               App copies, database and load balancer
└── pom.xml                    Libraries and build settings
```

## Documents

- [Setup](docs/SETUP.md): versions, scripts, settings and common problems
- [Deployment](docs/DEPLOYMENT.md): production mode and scaling
- [Architecture](docs/ARCHITECTURE.md): how the parts work together, and why
- [API](docs/API.md): the JSON endpoints, with examples

## Credits

Maintained by Prasanna S M.
