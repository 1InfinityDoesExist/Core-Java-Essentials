# comparator-combinators

Comparators compose: `comparing` picks a key, `thenComparing` breaks ties, and
`reversed` flips a direction.

- `/comparators/multi-key` - department ascending, then salary descending, then name.
- `/comparators/salary-desc` - a single reversed key.
- `/comparators/by-name` - natural key order.

```bash
mvn spring-boot:run
```
