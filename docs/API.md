# API

[Back to README](../README.md)

The API is read-only and returns JSON. It uses the same login session as the website, so
log in first, then open the address in the same browser.

## `GET /api/complaints/mine`

For students. Returns their own complaints, newest first.

```json
[
  {
    "id": 7,
    "title": "Fan not working",
    "category": "HOSTEL",
    "status": "IN_PROGRESS",
    "createdAt": "2026-04-10T09:30:00"
  }
]
```

- `category`: `HOSTEL`, `CLASSROOM`, `LAB`, `LIBRARY`, `TRANSPORT`, `CANTEEN` or `OTHER`
- `status`: `OPEN`, `IN_PROGRESS`, `RESOLVED` or `REJECTED`

## `GET /api/complaints/summary`

For staff. Returns the number of complaints in each status.

```json
{ "OPEN": 3, "IN_PROGRESS": 2, "RESOLVED": 8, "REJECTED": 1 }
```

## Errors

| Case | Result |
|---|---|
| Not logged in | Redirect to the login page |
| Logged in with the wrong role | `403 Forbidden` |
