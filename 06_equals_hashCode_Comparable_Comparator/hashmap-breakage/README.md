# hashmap-breakage

The classic bug: override equals but forget hashCode, and your key vanishes from
a HashMap.

- `/breakage/demo` - the same logical key returns null from the broken map because
  the two instances hash to different buckets; the fixed key works.

```bash
mvn spring-boot:run
```
