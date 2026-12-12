# symmetry-transitivity

Two famous ways a hand-written equals breaks its contract.

- Symmetry: a case-insensitive string recognises a plain String, but the String
  does not recognise it back.
- Transitivity: a color point that compares plain points blindly makes
  red = point and point = blue while red != blue.

`/broken-equals/demo` computes both and reports whether each law holds.

```bash
mvn spring-boot:run
```
