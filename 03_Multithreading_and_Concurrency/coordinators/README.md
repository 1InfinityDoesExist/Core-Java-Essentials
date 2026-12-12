# Coordinators

Two java.util.concurrent coordinators: `CountDownLatch` to wait for a set of workers, and
`Semaphore` to cap how many run at once.

Run:

```bash
mvn spring-boot:run
```

Endpoints:

- `POST /latch/await-all` — the main thread proceeds only after every worker counts down.
- `POST /semaphore/permits` — with N permits, the observed max concurrency never exceeds N.

`curl.sh` awaits 10 workers, then throttles 50 workers to 3 permits.
