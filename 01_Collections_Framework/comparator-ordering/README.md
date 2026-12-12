# Comparator Ordering

`Comparable` is a type's natural order; `Comparator` is an external rule you pass in. The contract
is a sign (negative / zero / positive), and you must never implement it by subtracting ints.

Run:

```bash
mvn spring-boot:run
```

Endpoints:

- `GET /sort/employees?by=name` — natural order via `Comparable.compareTo`.
- `GET /sort/employees?by=salary-desc` — `comparingLong(...).reversed()`.
- `GET /sort/employees?by=department-then-salary` — `comparing(...).thenComparing(...)` tie-breaks.
- `GET /sort/overflow-trap` — `(a - b)` misorders extreme ints; `Integer.compare` stays correct.

`curl.sh` runs three sorts and the overflow trap.
