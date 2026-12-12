# builder-vs-buffer

StringBuffer synchronizes every method so it is thread-safe; StringBuilder does
not, so it is faster but only safe within one thread.

- `/builders/thread-safety` - many threads append to a shared buffer; the
  StringBuffer length is always correct while the StringBuilder loses updates.
- `/builders/perf` - single-threaded, StringBuilder is faster because it skips locking.

```bash
mvn spring-boot:run
```
