# Wait / Notify

A bounded buffer coordinates a producer and a consumer. First with hand-written `synchronized` +
`wait`/`notifyAll` using the mandatory while-loop guard, then with a `BlockingQueue` that hides the
same handshake.

Run:

```bash
mvn spring-boot:run
```

Endpoints:

- `POST /producer-consumer/wait-notify` — produce into a small buffer, consume it back in order.
- `POST /producer-consumer/blocking-queue` — the same run using an ArrayBlockingQueue.

`curl.sh` runs both with a capacity-2 buffer and five items, so the buffer fills and drains repeatedly.
