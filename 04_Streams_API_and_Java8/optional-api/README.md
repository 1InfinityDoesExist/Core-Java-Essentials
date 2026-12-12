# optional-api

`Optional` models "maybe a value" without nulls and composes with map/flatMap/filter.

- `/optional/email/u2` - `map(User::email).orElse(...)` when email is missing.
- `/optional/orelse/u1` - proves `orElse` evaluates its argument eagerly while `orElseGet` does not.
- `/optional/corporate/u1` - `map` then `filter` then `map` chain.
- `/optional/require/u9` - `orElseThrow` maps to HTTP 404.

```bash
mvn spring-boot:run
```
