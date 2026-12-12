# treeset-vs-hashset

A sorted set decides duplicates with compareTo, while a hash set uses
equals/hashCode. When the two disagree, the sets disagree on size.

- `/set-semantics/demo` - `BigDecimal("1.0")` and `BigDecimal("1.00")` are
  compareTo-equal but not equals-equal, so TreeSet keeps one and HashSet keeps both.

```bash
mvn spring-boot:run
```
