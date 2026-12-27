# Architecture

[Back to README](../README.md)

## How a request works

```
Browser ──> Security ──> Controller ──> Service ──> Repository ──> Database
            who are      reads the      applies     reads and      H2 or
            you?         request        the rules   saves data     PostgreSQL
```

Example: a staff member sets a complaint to "In progress".

1. `SecurityConfig` checks that the user has the `STAFF` role.
2. `StaffController` checks that the form has a status and a note.
3. `ComplaintService` loads the complaint inside a transaction.
4. `Complaint.moveTo` checks the status rule and adds a line to the history.
5. The status and the history line are saved together.

## Data

```
Account 1 ───< Complaint 1 ───< StatusChange
```

| Table | What it stores |
|---|---|
| `accounts` | Name, email, password hash and role |
| `complaints` | Title, description, category, status and the student |
| `status_changes` | Each status change, with the note, the person and the time |

In production there are also two tables for login sessions, `spring_session` and
`spring_session_attributes`, so that every copy of the app knows who is logged in.

## Status rules

| From | Can move to |
|---|---|
| Open | In progress, Rejected |
| In progress | Resolved, Rejected |
| Resolved | In progress (reopen) |
| Rejected | Nothing, it is final |

The rules are in one place: `Status.canMoveTo`.

## Who can do what

| Action | Student | Staff |
|---|---|---|
| Raise a complaint | Yes | No |
| See complaints | Only their own | All |
| Change a status | No | Yes |

## Design choices

- **Packages are grouped by feature.** Everything about complaints is in one folder.
- **Another student's complaint gives "not found", not "forbidden".** So a student cannot
  learn that it exists.
- **Complaints have a version number.** If two staff members change one at the same moment,
  the second change is refused instead of overwriting the first.
- **Passwords are stored as BCrypt hashes**, never as plain text.
- **There is no default staff password.** It must be given when the app starts.

## Known limits

- Development mode uses H2, which is only for learning and small demos. Production mode uses
  PostgreSQL. See [Deployment](DEPLOYMENT.md).
- There is no email notification, file upload or password reset.
- Login attempts are not limited.
