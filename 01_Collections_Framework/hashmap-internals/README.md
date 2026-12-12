# HashMap Internals

`TeachingHashMap` is a transparent map that runs the real HashMap mechanism so each step is
observable: `spread(h) = h ^ (h >>> 16)`, `index = (capacity - 1) & spread`, separate chaining,
the treeify decision (a bin reaching 8 entries with the table at 64 turns into a red-black bin),
and the resize split (each entry stays at its index or moves to `index + oldCapacity`). It reports
the treeify and resize decisions and the constants; it does not implement the red-black rotations.

The `mutable-key` endpoint uses a real `java.util.HashMap` to show the stranded-entry bug for real.

Run:

```bash
mvn spring-boot:run
```

Endpoints:

- `GET /hashmap/spread?key=Ravi` — hashCode, spread, and masked index at capacities 16/32/64/128.
- `GET /hashmap/buckets?keys=Ravi,Anil,Priya` — per-key placement and the bucket distribution.
- `GET /hashmap/treeify?count=12` — colliding keys, min-treeify resize to 64, then the treeified bin.
- `GET /hashmap/resize?additions=50` — capacity growth and the lo/hi split of the last resize.
- `GET /hashmap/contract/constant-hashcode?count=1000` — a good hashCode vs a constant one (O(n)).
- `GET /hashmap/contract/mutable-key` — a mutated key becomes unreachable and lookups return null.

`curl.sh` runs all six.
