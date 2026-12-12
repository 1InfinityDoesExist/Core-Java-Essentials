#!/usr/bin/env bash

BODY='{"threads":8,"incrementsPerThread":100000}'

curl --request POST http://localhost:8402/race/unsafe \
  --header 'Content-Type: application/json' --data "$BODY"
echo

curl --request POST http://localhost:8402/race/volatile \
  --header 'Content-Type: application/json' --data "$BODY"
echo

curl --request POST http://localhost:8402/race/synchronized \
  --header 'Content-Type: application/json' --data "$BODY"
echo

curl --request POST http://localhost:8402/race/atomic \
  --header 'Content-Type: application/json' --data "$BODY"
echo

curl --request POST http://localhost:8402/race/longadder \
  --header 'Content-Type: application/json' --data "$BODY"
echo

curl --request POST http://localhost:8402/atomics/cas-loop \
  --header 'Content-Type: application/json' \
  --data '{"threads":8,"depositsPerThread":50000,"amount":10}'
echo

curl --request GET 'http://localhost:8402/atomics/aba'
echo
