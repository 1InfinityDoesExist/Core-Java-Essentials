#!/usr/bin/env bash

curl --request POST http://localhost:8407/latch/await-all \
  --header 'Content-Type: application/json' \
  --data '{"workers":10}'
echo

curl --request POST http://localhost:8407/semaphore/permits \
  --header 'Content-Type: application/json' \
  --data '{"permits":3,"workers":50}'
echo
