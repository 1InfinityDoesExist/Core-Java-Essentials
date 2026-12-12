# records-auto

A record auto-generates equals, hashCode and toString from its components, so it
is a correct value object with zero boilerplate.

- `/records/demo` - two equal `GeoPoint` records are equal, share a hashCode,
  print cleanly and work as a HashMap key.

```bash
mvn spring-boot:run
```
