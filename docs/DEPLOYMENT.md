# Deployment and scaling

[Back to README](../README.md)

## The parts

```
                    ┌──> App copy 1 ──┐
Browser ──> Nginx ──┼──> App copy 2 ──┼──> PostgreSQL
                    └──> App copy N ──┘
```

Nginx is the load balancer. It sends each request to the copy with the fewest open connections.

## Development and production

| | Development | Production |
|---|---|---|
| Start | `run.sh dev` | `run.sh docker` |
| Database | H2 file | PostgreSQL |
| Tables made by | Hibernate | Flyway files in `db/migration` |
| Login sessions | In memory | In PostgreSQL |
| Copies | 1 | 2 or more |

## Why more copies work

- **Login sessions are in the database.** Any copy can answer any user, and users stay
  logged in when one copy stops.
- **The app keeps no user files or data on its own disk.**
- **Complaints have a version number.** Two copies cannot overwrite each other's change.
- **Flyway uses a lock**, so copies that start together do not create the tables twice.
- **Health checks** tell Docker when a copy is ready.
- **A stopping copy finishes its current requests first.**

## Change the number of copies

```bash
./scripts/run.sh docker 4
```

Each copy can open `KURAL_DB_POOL_SIZE` database connections. Keep this rule:

```
copies x KURAL_DB_POOL_SIZE  <  PostgreSQL max_connections (100 by default)
```

Example: 4 copies x 10 = 40, which is fine. 12 copies x 10 = 120, which is too many.

## Change the database

Never edit a migration file that has already run. Add a new one, such as
`V3__add_priority.sql`, and change the entity class to match.

## Before real users

`compose.yaml` runs everything on **one** computer. If that computer stops, the site stops.
Do these things first:

- [ ] **HTTPS.** Add a certificate to Nginx and set `KURAL_SECURE_COOKIES=true`. If another
      proxy handles HTTPS in front of Nginx, change `X-Forwarded-Proto` in
      `deploy/nginx.conf` to match.
- [ ] **Backups.** For example, every day:
      `docker compose exec -T db pg_dump -U kural kural > backup.sql`.
      Also practise restoring one.
- [ ] **Passwords.** Keep them in a secret store instead of a `.env` file.
- [ ] **Login limits.** The app does not limit wrong password attempts yet.
- [ ] **Monitoring.** Get a message when the site is down.
- [ ] **Load test.** Measure with a tool such as k6 before you decide how many copies you need.

For more than one computer, use a managed PostgreSQL and run the same Docker image on a
platform such as Kubernetes, Azure Container Apps or AWS ECS. They can add copies
automatically. Use `/actuator/health/liveness` and `/actuator/health/readiness` as the checks.
