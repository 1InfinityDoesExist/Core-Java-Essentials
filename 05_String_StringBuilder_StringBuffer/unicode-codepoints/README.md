# unicode-codepoints

Java stores text as UTF-16, so characters outside the Basic Multilingual Plane
(such as emoji) take two chars, called a surrogate pair.

- `/unicode/inspect` - shows `length` (char count) versus `codePointCount` (real
  characters) for a string containing emoji.

```bash
mvn spring-boot:run
```
