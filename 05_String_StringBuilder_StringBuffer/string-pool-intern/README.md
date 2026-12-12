# string-pool-intern

String literals live in a shared pool, so identical literals are the same object.
`new String(...)` forces a separate object; `intern()` returns the pooled one.

- `/pool/identity` - shows `==` is true for literals, false for `new String`, and
  true again after `intern`, while `equals` is always true.

```bash
mvn spring-boot:run
```
