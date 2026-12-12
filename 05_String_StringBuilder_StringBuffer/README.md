# String, StringBuilder and StringBuffer

Runnable Spring Boot modules covering the string type family from immutability to Unicode.

| Module | Demonstrates | Port |
| --- | --- | --- |
| immutability | String methods return new objects; the original never mutates | 8601 |
| string-pool-intern | literal pool, `==` vs `equals`, `new String`, `intern` | 8602 |
| builder-vs-buffer | StringBuffer thread-safety vs StringBuilder speed | 8603 |
| concatenation-internals | `+` in a loop is O(n^2); StringBuilder is O(n) | 8604 |
| builder-capacity | internal char buffer capacity and doubling growth | 8605 |
| common-methods | everyday String methods | 8606 |
| text-blocks | text blocks and modern String methods | 8607 |
| unicode-codepoints | surrogate pairs, length vs code-point count | 8608 |

Run one module:

```bash
cd immutability && mvn spring-boot:run
```
