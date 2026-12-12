# parallel-streams

Parallel streams split work across the common ForkJoin pool. They help only for
CPU-heavy, stateless, associative work on large data.

- `/parallel/prime-count?limit=1000000` - sequential vs parallel timing of a CPU-bound filter.
- `/parallel/unsafe?limit=500000` - shared mutable state races; an `AtomicInteger` stays correct.
- `/parallel/ordering` - `forEach` is unordered while `forEachOrdered` preserves encounter order.
- `/parallel/sum?limit=1000000` - a correct associative `reduce` parallelises safely.

```bash
mvn spring-boot:run
```
