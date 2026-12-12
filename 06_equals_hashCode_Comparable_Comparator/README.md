# equals, hashCode, Comparable and Comparator

Runnable Spring Boot modules covering object equality and ordering.

| Module | Demonstrates | Port |
| --- | --- | --- |
| equals-hashcode-contract | a correct value object; equal objects share a hashCode | 8701 |
| hashmap-breakage | override equals but not hashCode and the key vanishes | 8702 |
| comparable-natural-order | `Comparable` drives sort, TreeSet and binarySearch | 8703 |
| comparator-combinators | `comparing`, `thenComparing`, `reversed` | 8704 |
| comparator-overflow | never subtract to compare; use `Integer.compare` | 8705 |
| treeset-vs-hashset | TreeSet dedups by compareTo, HashSet by equals/hashCode | 8706 |
| records-auto | records auto-generate equals, hashCode and toString | 8707 |
| symmetry-transitivity | how equals contracts break | 8708 |

Run one module:

```bash
cd hashmap-breakage && mvn spring-boot:run
```
