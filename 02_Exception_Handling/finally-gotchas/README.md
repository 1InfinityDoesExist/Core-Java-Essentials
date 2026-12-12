# Finally Gotchas

`finally` always runs, which makes it perfect for cleanup and dangerous for control flow: a `return`
inside it overwrites the real result, and a `throw` inside it discards the real exception.

Run:

```bash
mvn spring-boot:run
```

Endpoints:

- `GET /finally/return-override` — the try returns 1, the finally returns 2, and the caller gets 2.
- `GET /finally/throw-masks` — a throw in finally replaces the original exception, which is lost.
- `GET /finally/always-runs` — a trace proving finally runs on the normal, caught, and propagating paths.

`curl.sh` runs all three.
