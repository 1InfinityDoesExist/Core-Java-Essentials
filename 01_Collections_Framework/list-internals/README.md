# List Internals

Transparent re-implementations of the two list backings, so the mechanism is visible in code:

- `GrowableList` mirrors `ArrayList`: one array, `size` vs `capacity`, growth of `old + (old >> 1)`
  and a `System.arraycopy` shift on a middle insert.
- `NodeList` mirrors `LinkedList`: doubly-linked nodes with no index, so `get(i)` walks from the
  nearer end.

Run:

```bash
mvn spring-boot:run
```

Endpoints:

- `GET /lists/arraylist/growth?additions=100` — the capacity growth sequence (10, 15, 22, 33 ...).
- `GET /lists/arraylist/insert-cost?size=1000&index=0` — elements shifted for a middle insert.
- `GET /lists/access?size=1000&index=999` — ArrayList reads (1) vs LinkedList hops walked.

`curl.sh` runs a growth trace, a worst-case and best-case insert, and a random-access comparison.
