# concatenation-internals

Because String is immutable, `s = s + "x"` in a loop copies the whole string
every pass, which is quadratic. One StringBuilder appends into a reused buffer.

- `/concat/compare?iterations=40000` - times both approaches and prints the gap.

```bash
mvn spring-boot:run
```
