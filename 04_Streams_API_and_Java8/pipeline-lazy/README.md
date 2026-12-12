# pipeline-lazy

Shows that a stream is a lazy pipeline: nothing runs until a terminal operation
pulls elements one at a time through the fused intermediate stages.

- `/pipeline/lazy-trace` - `findFirst` short-circuits, so only the first peripheral flows the whole way.
- `/pipeline/stateful-trace` - `sorted` is a stateful barrier: every element enters before any leaves.
- `/pipeline/revenue?category=peripherals` - map/filter/reduce over the catalog.

```bash
mvn spring-boot:run
```
