# Streams API and Java 8

Runnable Spring Boot modules that demonstrate the Streams pipeline model end to end.

| Module | Demonstrates | Port |
| --- | --- | --- |
| pipeline-lazy | source/intermediate/terminal, laziness and fusion, stateless vs stateful, short-circuit | 8501 |
| collectors-toolkit | groupingBy, partitioningBy, joining, toMap, counting, averaging, summarizing | 8502 |
| flatmap-flattening | flatMap over nested structures and mapMulti | 8503 |
| primitive-streams | IntStream/LongStream/DoubleStream, no boxing, summary statistics | 8504 |
| optional-api | Optional map/flatMap/filter and orElse vs orElseGet | 8505 |
| parallel-streams | parallel speedups and when NOT to parallelise | 8506 |
| method-references | static, bound, unbound and constructor references | 8507 |
| infinite-streams | iterate/generate with limit, takeWhile, dropWhile | 8508 |

Run one module:

```bash
cd pipeline-lazy && mvn spring-boot:run
```
