# Deadlock

Two threads lock two accounts in opposite order and deadlock. The service detects the wait-for cycle
with `ThreadMXBean.findDeadlockedThreads` (the programmatic version of a jstack thread dump) and then
breaks it by interrupting the interruptible locks. The fix acquires both locks in one global order,
so a cycle can never form.

Run:

```bash
mvn spring-boot:run
```

Endpoints:

- `POST /deadlock/demo` — forms a real deadlock, detects it, and resolves it by interrupt.
- `POST /deadlock/fixed` — the same transfers with a global lock order; both complete, no deadlock.

`curl.sh` runs the deadlock demo and the fixed version.
