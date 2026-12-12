# builder-capacity

A StringBuilder wraps a char buffer that starts at capacity 16 and grows by
roughly doubling (`oldCapacity * 2 + 2`) whenever it fills up.

- `/capacity/growth?chars=100` - logs every reallocation as the buffer doubles.
- `/capacity/presized?capacity=1000&chars=1000` - presizing avoids reallocation entirely.

```bash
mvn spring-boot:run
```
