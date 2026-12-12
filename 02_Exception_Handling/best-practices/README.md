# Best Practices

Never swallow, and log OR rethrow but not both. This module shows the hidden bug an empty catch
creates and the duplicate-log noise of log-and-rethrow.

Run:

```bash
mvn spring-boot:run
```

Endpoints:

- `GET /process/swallowed` — an empty catch reports SUCCESS while the charge silently failed.
- `GET /process/surfaced?amount=-10.00` — validation surfaces the failure as a clean 400.
- `GET /logging/anti-pattern` — log-and-rethrow logs the same failure twice.
- `GET /logging/correct` — log-or-rethrow logs it once at the boundary.

`curl.sh` runs the swallow, a valid and invalid surfaced charge, and both logging strategies.
