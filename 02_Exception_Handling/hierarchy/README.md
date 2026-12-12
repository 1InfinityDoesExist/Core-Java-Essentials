# Exception Hierarchy

Classifies a real throwable by loading its class and testing assignability against `Error`,
`RuntimeException`, and `Exception`, then applies the recoverability test to the checked-vs-unchecked
design decision.

Run:

```bash
mvn spring-boot:run
```

Endpoints:

- `GET /hierarchy/classify?type=IOException` — category, whether the compiler enforces it, advice.
- `POST /hierarchy/decide` — send `{situation, callerCanRecover}` for a checked/unchecked recommendation.
- `GET /hierarchy/tree` — the Throwable tree with examples in each branch.

`curl.sh` classifies a checked, an unchecked, and an error, then runs a decision and the tree.
