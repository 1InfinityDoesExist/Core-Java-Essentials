# Collection Chooser

The decision tree as a service: describe the requirement and get a collection with its Big-O and the
reasoning, plus a full Big-O catalog for reference.

Run:

```bash
mvn spring-boot:run
```

Endpoints:

- `POST /choose` — send `{shape, ordering, threadSafe, priority, accessPattern}` and get a
  recommendation. `shape` is list/set/map/queue; `ordering` is none/insertion/sorted.
- `GET /choose/catalog` — the Big-O table for every common collection.

`curl.sh` runs a sorted map, a concurrent map, an ends-access list, and the catalog.
