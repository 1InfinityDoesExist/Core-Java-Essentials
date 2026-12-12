# Optional vs Exceptions

A missing value that the caller can expect is not exceptional. This module returns `Optional` for an
expected miss, throws for a genuine error, and benchmarks the cost difference.

Run:

```bash
mvn spring-boot:run
```

Endpoints:

- `GET /users/{id}/optional` — returns 200 with `found` true/false; absence is a normal outcome.
- `GET /users/{id}` — `orElseThrow` returns 404 when the user is genuinely missing.
- `GET /cost/benchmark?iterations=100000` — throwing per miss vs Optional per miss; the throw path is
  far slower because each Throwable walks the stack via fillInStackTrace.

`curl.sh` runs a hit, an Optional miss, a throwing miss, and the benchmark.
