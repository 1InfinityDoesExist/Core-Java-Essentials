# Multi-Catch

One catch block can handle several unrelated exception types, and a broader catch must come after
the specific ones. This module triggers different failures and reports which catch handled each.

Run:

```bash
mvn spring-boot:run
```

Endpoints:

- `GET /parse?kind=number` — NumberFormatException, handled by the multi-catch.
- `GET /parse?kind=array` — ArrayIndexOutOfBoundsException, handled by the multi-catch.
- `GET /parse?kind=divide` — ArithmeticException, handled by the multi-catch.
- `GET /parse?kind=null` — NullPointerException, handled by the broader RuntimeException catch.

`curl.sh` runs all four kinds.
