# Deque and Heap

`ArrayDeque` is the real stack and the real queue; `PriorityQueue` is a binary heap in an array.

Run:

```bash
mvn spring-boot:run
```

Endpoints:

- `POST /deque/stack` — push then pop, showing LIFO order (a browsing back-stack).
- `POST /deque/queue` — offer then poll, showing FIFO order (a print-job queue).
- `POST /heap/top-k` — a size-k min-heap for the k largest values; the response also shows the raw
  heap iteration order, which is deliberately NOT sorted (only the head is ordered).

`curl.sh` runs a stack trace, a queue trace, and a top-3 query.
