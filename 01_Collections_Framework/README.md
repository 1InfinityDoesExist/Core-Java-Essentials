# Collections Framework Spring Boot Examples

These independent applications implement the code-oriented examples from
`Collections_Framework.pdf`. Each module runs a real mechanism from the framework and
returns the observable result so a learner can see internals working, not just read about them.

| Module | Port | Demonstrates |
|---|---:|---|
| `list-internals` | 8201 | ArrayList size vs capacity and ×1.5 growth, arraycopy shift cost, LinkedList node walk |
| `hashmap-internals` | 8202 | spread → mask → bucket, chaining, treeify at 8, resize split, equals/hashCode contract |
| `map-ordering` | 8203 | LinkedHashMap insertion vs access-order LRU, TreeMap floor/ceiling/range navigation |
| `deque-and-heap` | 8204 | ArrayDeque as stack and queue, PriorityQueue binary heap and top-K |
| `fail-fast-iterator` | 8205 | ConcurrentModificationException via modCount, and the three correct fixes |
| `comparator-ordering` | 8206 | Comparable vs Comparator, the subtract-overflow trap, comparing/thenComparing |
| `concurrent-collections` | 8207 | Hashtable/synchronizedMap vs ConcurrentHashMap, compound-op race, unmodifiable views |
| `collection-chooser` | 8208 | The decision tree: pick a collection from requirements with Big-O rationale |

Build every module:

```bash
mvn clean verify
```

Run one module:

```bash
mvn -pl hashmap-internals spring-boot:run
```

Each module has its own `README.md` and `curl.sh`.
