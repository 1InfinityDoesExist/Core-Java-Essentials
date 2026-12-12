# Try-With-Resources

A `TrackingResource` implements `AutoCloseable` and logs every open, use, and close, so the ordering
and the suppressed-exception machinery are visible.

Run:

```bash
mvn spring-boot:run
```

Endpoints:

- `GET /resources/close-order` — three resources close in reverse order of opening.
- `GET /resources/suppressed` — the body exception wins; the failing close is attached as suppressed.
- `GET /resources/old-finally-masking` — a throw in a hand-written finally silently loses the original.

`curl.sh` runs all three.
