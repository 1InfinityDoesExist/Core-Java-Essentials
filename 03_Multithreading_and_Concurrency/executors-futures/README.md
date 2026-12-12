# Executors and Futures

Run work on pools, not raw threads: ExecutorService with Futures, CompletableFuture for async
composition, and the ThreadPoolExecutor fill-order that explains the unbounded-queue trap.

Run:

```bash
mvn spring-boot:run
```

Endpoints:

- `POST /executor/submit` — submit Callables to a fixed pool and collect their Future results.
- `GET /completable-future/pipeline` — two async fetches combined, transformed, and joined with allOf.
- `GET /pool/fill-order` — a bounded pool (core 2, queue 2, max 4) accepts 6 tasks and rejects 4.

`curl.sh` runs all three.
