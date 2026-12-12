# Thread Basics

Thread vs Runnable vs Callable, the run()/start() distinction, and the six-state lifecycle.

Run:

```bash
mvn spring-boot:run
```

Endpoints:

- `GET /threads/run-vs-start` — run() executes on the caller; only start() spawns a new thread.
- `GET /threads/callable?input=9` — a Callable returns a value through a Future.
- `GET /threads/lifecycle` — observes NEW then WAITING (parked in wait) then TERMINATED.

`curl.sh` runs all three.
