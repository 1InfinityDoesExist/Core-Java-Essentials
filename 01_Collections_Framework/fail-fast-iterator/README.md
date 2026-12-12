# Fail-Fast Iterator

Removing from a list inside a for-each loop trips the fail-fast `modCount` check and throws
`ConcurrentModificationException`. This module throws it for real, then shows the three correct
fixes.

Run:

```bash
mvn spring-boot:run
```

Endpoints:

- `GET /iterator/cme` — the buggy for-each remove, caught and reported.
- `GET /iterator/fix/iterator-remove` — `Iterator.remove()` keeps modCount in sync.
- `GET /iterator/fix/remove-if` — `removeIf(predicate)`, the elegant bulk filter.
- `GET /iterator/fix/copy-on-write` — `CopyOnWriteArrayList` iterates a snapshot, so writes are safe.

`curl.sh` runs the failure and all three fixes.
