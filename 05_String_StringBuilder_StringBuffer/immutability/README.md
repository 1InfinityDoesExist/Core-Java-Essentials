# immutability

Every String method that looks like a mutation actually returns a brand new
String; the receiver is never changed.

- `/immutability/demo` - `toUpperCase`, `replace` and `concat` all return new
  objects while `original` still equals `codivora`.

```bash
mvn spring-boot:run
```
