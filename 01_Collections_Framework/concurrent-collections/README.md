# Concurrent Collections

Thread-safe on one operation is not thread-safe on two. This module shows the compound-op race, the
ConcurrentHashMap null ban, and unmodifiable views.

Run:

```bash
mvn spring-boot:run
```

Endpoints:

- `POST /concurrent/lost-updates` — many threads increment a shared entry via `get`-then-`put`
  (compound, loses updates) versus the atomic `merge`; the response shows how many updates vanished.
- `GET /concurrent/null-keys` — HashMap allows one null key; ConcurrentHashMap rejects null.
- `GET /concurrent/unmodifiable` — a mutator on an immutable view throws UnsupportedOperationException.

`curl.sh` runs the lost-updates race, the null-key comparison, and the unmodifiable view.
