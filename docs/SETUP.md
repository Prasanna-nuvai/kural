# Setup

[Back to README](../README.md)

## Versions

What you install:

| Tool | Version | Needed for |
|---|---|---|
| Java (JDK) | 17 or newer | Development |
| Docker | A recent version, with BuildKit | Production style |
| Docker Compose | 2 or newer | Production style |

You need Java **or** Docker, not both. You do not install Maven: `./mvnw` downloads it.

What the project uses:

| Part | Version | Set in |
|---|---|---|
| Spring Boot | 4.2.0 | `pom.xml` |
| Maven | 3.10.2 | `.mvn/wrapper/maven-wrapper.properties` |
| Java in Docker | 21 | `Dockerfile` |
| PostgreSQL | 17 | `compose.yaml` |
| Nginx | 1.30 | `compose.yaml` |

Spring Boot chooses the versions of the other libraries.

## Steps

```bash
git clone https://github.com/Prasanna-nuvai/kural.git
cd kural
./scripts/setup.sh
./scripts/run.sh dev
```

`setup.sh` checks your tools and creates a `.env` file with random passwords. It installs
nothing, and it never changes a `.env` that already exists.

On Windows, run the scripts in Git Bash or WSL.

| Command | What it does |
|---|---|
| `./scripts/run.sh dev` | Runs one copy with H2. Data is in `./data` |
| `./scripts/run.sh test` | Runs the tests |
| `./scripts/run.sh docker` | Runs production style with Docker |
| `./scripts/run.sh docker 4` | The same, with 4 copies of the app |
| `./scripts/run.sh logs` | Shows the Docker logs |
| `./scripts/run.sh stop` | Stops Docker and keeps the data |

## Settings

These are in `.env`:

| Name | Meaning |
|---|---|
| `KURAL_PORT` | The port you open in the browser |
| `KURAL_STAFF_EMAIL`, `KURAL_STAFF_PASSWORD` | The first staff login |
| `KURAL_DB_PASSWORD` | PostgreSQL password |
| `KURAL_DB_POOL_SIZE` | Database connections for each copy |
| `KURAL_REPLICAS` | How many copies of the app to run |
| `KURAL_SECURE_COOKIES` | `true` when the site uses HTTPS |

The staff and database passwords are used only the first time, when the account and the
database are created. Changing them in `.env` later does not change the saved ones.

## Common problems

| Problem | What to do |
|---|---|
| "Port 8080 is already in use" | Change `KURAL_PORT` in `.env` |
| "There is no .env file" | Run `./scripts/setup.sh` |
| You cannot stay logged in with Docker | Without HTTPS, set `KURAL_SECURE_COOKIES=false` |
| Docker says "permission denied" | Start Docker, and check that your user may use it |
