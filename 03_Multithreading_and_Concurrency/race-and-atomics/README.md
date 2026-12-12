# Race and Atomics

A lost-update race, then every fix. The headline result: volatile does NOT fix `count++`.

Run:

```bash
mvn spring-boot:run
```

Endpoints (all race endpoints take `{threads, incrementsPerThread}`):

- `POST /race/unsafe` — a plain long counter loses updates.
- `POST /race/volatile` — a volatile counter STILL loses updates (visibility is not atomicity).
- `POST /race/synchronized` — synchronized makes it correct.
- `POST /race/atomic` — AtomicLong.incrementAndGet makes it correct, lock-free.
- `POST /race/longadder` — LongAdder stripes the count across cells for high contention.
- `POST /atomics/cas-loop` — a manual compare-and-set deposit loop, reporting retries under contention.
- `GET /atomics/aba` — a plain CAS is fooled by A -> B -> A; AtomicStampedReference detects it.

`curl.sh` runs every strategy with the same load so the lost updates are directly comparable.
