# collectors-toolkit

Every workhorse `Collectors` factory over a small sales dataset.

- `/analytics/by-category` - `groupingBy` with a `reducing` downstream to sum `BigDecimal`.
- `/analytics/partition?threshold=5000` - `partitioningBy` with a `mapping` downstream.
- `/analytics/product-index` - `toMap`.
- `/analytics/region-counts` - `groupingBy` + `counting`.
- `/analytics/catalog-line` - `joining` with prefix and suffix.
- `/analytics/avg-by-category` - `averagingDouble`.
- `/analytics/quantity-summary` - `summarizingInt`.

```bash
mvn spring-boot:run
```
