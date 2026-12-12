# flatmap-flattening

`flatMap` turns a stream of orders into a flat stream of line items so the whole
catalogue can be queried at once.

- `/flatmap/all-items` - every line item across all orders.
- `/flatmap/distinct-skus` - flatten then de-duplicate and sort.
- `/flatmap/total-units` - flatten then `mapToInt` and `sum`.
- `/flatmap/flatten-tags` - flatten nested `List<List<String>>`.
- `/flatmap/expand` - `mapMulti` expands each item into one pick per unit.

```bash
mvn spring-boot:run
```
