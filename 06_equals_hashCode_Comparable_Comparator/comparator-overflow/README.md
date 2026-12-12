# comparator-overflow

A comparator must never subtract to compare: `(int)(a - b)` overflows for values
far apart and returns the wrong sign.

- `/overflow/demo` - the subtract comparator scrambles the order while
  `Comparator.naturalOrder` (backed by `Long.compare`) is correct.

```bash
mvn spring-boot:run
```
