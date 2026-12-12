# Custom Exceptions

Domain-named exceptions that carry the failing data as typed fields, each declaring a
`serialVersionUID`, so a catcher can react programmatically instead of parsing a string.

Run:

```bash
mvn spring-boot:run
```

Endpoints:

- `POST /accounts/transfer` — a successful transfer, or `InsufficientFundsException` (HTTP 409 with
  accountId/requested/available) or `AccountNotFoundException` (HTTP 404 with accountId).
- `GET /accounts/{id}` — fetch an account, 404 when missing.

`curl.sh` runs a success, an insufficient-funds failure, an unknown-account failure, and a fetch.
