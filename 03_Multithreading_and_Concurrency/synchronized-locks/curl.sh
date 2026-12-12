#!/usr/bin/env bash

curl --request POST http://localhost:8404/locks/synchronized/transfer \
  --header 'Content-Type: application/json' \
  --data '{"threads":8,"transfersPerThread":100000,"amount":5}'
echo

curl --request GET 'http://localhost:8404/locks/reentrant/try-lock'
echo

curl --request GET 'http://localhost:8404/locks/reentrant/reentrancy'
echo
