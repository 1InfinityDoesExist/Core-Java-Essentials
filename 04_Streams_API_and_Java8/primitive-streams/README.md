# primitive-streams

`IntStream`, `LongStream` and `DoubleStream` avoid the boxing tax of
`Stream<Integer>` and add numeric terminals for free.

- `/primitives/range-sum?n=100` - `IntStream.rangeClosed` widened to `long`.
- `/primitives/stats` - `summaryStatistics` in one pass.
- `/primitives/average` - `OptionalDouble` from `average`.
- `/primitives/max-temperature` - `DoubleStream.max`.
- `/primitives/boxed?n=5` - `boxed` back to `List<Integer>`.
- `/primitives/factorial?n=10` - `LongStream.reduce`.

```bash
mvn spring-boot:run
```
