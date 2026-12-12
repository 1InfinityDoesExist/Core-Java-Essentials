# infinite-streams

`Stream.iterate` and `Stream.generate` build unbounded streams; a short-circuit
such as `limit`, `takeWhile` or `dropWhile` makes them finite.

- `/infinite/naturals?n=10` - `iterate` + `limit`.
- `/infinite/fibonacci?n=10` - `iterate` carrying a rolling pair.
- `/infinite/backoff?steps=6` - doubling retry delays.
- `/infinite/take-while?bound=5` - `takeWhile` stops at the first failure.
- `/infinite/drop-while?bound=5` - `dropWhile` skips the leading run.
- `/infinite/tokens?n=5` - `generate` with a supplier.

```bash
mvn spring-boot:run
```
