# Map Ordering

Ordered maps with the real JDK classes, so the behaviour is exactly production behaviour:

- `LruCache` extends `LinkedHashMap` in access-order mode and overrides `removeEldestEntry` — a
  complete LRU cache in a few lines.
- `TreeMap` gives sorted iteration plus `floor/ceiling/lower/higher` and `headMap/tailMap` ranges.

Run:

```bash
mvn spring-boot:run
```

Endpoints:

- `POST /maps/lru` — run put/get operations against a capped LRU cache; see the order and evictions.
- `GET /maps/linkedhashmap/order?keys=delhi,mumbai` — insertion order vs HashMap iteration order.
- `GET /maps/treemap/navigate?keys=540,600,660&query=630` — a meeting-time scheduler using
  floor/ceiling/range navigation (keys are minutes past midnight).

`curl.sh` runs an LRU eviction, an ordering comparison, and a TreeMap navigation.
