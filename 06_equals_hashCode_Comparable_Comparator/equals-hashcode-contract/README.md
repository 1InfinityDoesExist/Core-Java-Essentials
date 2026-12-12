# equals-hashcode-contract

A correct value object overrides both equals and hashCode from the same fields.

- `/contract/demo` - two equal `Money` objects share a hashCode, collapse to one
  entry in a HashSet, and a HashMap lookup with a different-but-equal key still hits.

```bash
mvn spring-boot:run
```
