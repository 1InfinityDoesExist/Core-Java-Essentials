# Synchronized and Locks

The intrinsic monitor (`synchronized`) and its richer sibling `ReentrantLock`.

Run:

```bash
mvn spring-boot:run
```

Endpoints:

- `POST /locks/synchronized/transfer` — many threads move money between two accounts; the
  synchronized transfer keeps the total conserved.
- `GET /locks/reentrant/try-lock` — tryLock with a timeout gives up while the lock is held and
  succeeds once it is free.
- `GET /locks/reentrant/reentrancy` — the hold count climbs 1, 2 and unwinds 1, 0 as the same thread
  re-enters.

`curl.sh` runs the guarded transfer, the tryLock scenario, and the reentrancy trace.
