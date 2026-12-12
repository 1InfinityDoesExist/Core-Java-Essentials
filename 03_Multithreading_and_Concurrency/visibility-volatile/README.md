# Visibility and Volatile

A worker loops until a stop flag is set. The main thread sets it after 100ms. Both runs are bounded
by a 2-second safety deadline so the request can never hang.

Run:

```bash
mvn spring-boot:run
```

Endpoints:

- `GET /visibility/plain-flag` — a plain field has no happens-before edge; on a HotSpot JVM the loop
  read is hoisted, the worker never sees the signal, and it stops only at the deadline (~2000ms).
- `GET /visibility/volatile-flag` — a volatile read reloads each iteration, so the worker stops
  almost immediately (~100ms), with `workerSawSignal` true.

`curl.sh` runs both so you can compare `elapsedMillis` and `workerSawSignal`.
