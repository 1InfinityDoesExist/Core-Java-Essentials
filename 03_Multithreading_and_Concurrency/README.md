# Multithreading and Concurrency Spring Boot Examples

These independent applications implement the code-oriented examples from
`Multithreading_and_Concurrency.pdf`. Java concurrency reduces to two problems — atomicity and
visibility — and every module maps a mechanism to them and returns the observed result.

| Module | Port | Demonstrates |
|---|---:|---|
| `thread-basics` | 8401 | Thread vs Runnable vs Callable, run() vs start(), the six lifecycle states |
| `race-and-atomics` | 8402 | A lost-update race, then fixes: synchronized, AtomicLong, LongAdder, CAS, ABA |
| `visibility-volatile` | 8403 | A stop-flag that a plain field may never see, and volatile that always does |
| `synchronized-locks` | 8404 | Intrinsic locks, ReentrantLock tryLock with timeout, and lock reentrancy |
| `wait-notify` | 8405 | Producer-consumer with the while-loop guard, then the same with a BlockingQueue |
| `executors-futures` | 8406 | ExecutorService + Future, CompletableFuture composition, the pool fill-order |
| `coordinators` | 8407 | CountDownLatch to await workers and Semaphore to cap concurrency |
| `deadlock` | 8408 | A real deadlock detected via ThreadMXBean, then fixed with a global lock order |

Build every module:

```bash
mvn clean verify
```

Run one module:

```bash
mvn -pl race-and-atomics spring-boot:run
```

Each module has its own `README.md` and `curl.sh`.
