# Exception Handling Spring Boot Examples

These independent applications implement the code-oriented examples from `Exception_Handling.pdf`.
Each module runs a real mechanism and returns the observable result, so failing well is visible.

| Module | Port | Demonstrates |
|---|---:|---|
| `hierarchy` | 8301 | Throwable → Error/Exception → checked vs unchecked, and the recoverability test |
| `try-with-resources` | 8302 | AutoCloseable, reverse close order, suppressed exceptions, the old-finally masking bug |
| `custom-exceptions` | 8303 | Domain-named exceptions with serialVersionUID, (message, cause), typed fields |
| `exception-translation` | 8304 | Wrapping across layers with the cause preserved vs dropped (the Caused-by chain) |
| `finally-gotchas` | 8305 | finally always runs, and return/throw inside it overwrites or masks the real result |
| `multi-catch` | 8306 | Multi-catch, specific-first ordering, one handler for several types |
| `best-practices` | 8307 | Swallowing vs surfacing, and log-OR-rethrow vs the double-logging anti-pattern |
| `optional-vs-exceptions` | 8308 | Optional for an expected miss vs throwing, and why exceptions-as-flow are slow |

Build every module:

```bash
mvn clean verify
```

Run one module:

```bash
mvn -pl try-with-resources spring-boot:run
```

Each module has its own `README.md` and `curl.sh`.
