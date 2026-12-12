# Exception Translation

A repository throws a low-level checked `PersistenceException`; the service catches it and rethrows a
domain `OrderLoadException`. When the cause is carried through, the Caused-by chain reaches the real
root; when it is dropped, the trace is truncated at the service layer.

Run:

```bash
mvn spring-boot:run
```

Endpoints:

- `GET /orders/{id}` — a known id returns the order; an unknown id fails with the full cause chain.
- `GET /orders/{id}?dropCause=true` — the same failure with the cause dropped, showing the truncation.

`curl.sh` runs a success, a cause-preserved failure, and a cause-dropped failure.
