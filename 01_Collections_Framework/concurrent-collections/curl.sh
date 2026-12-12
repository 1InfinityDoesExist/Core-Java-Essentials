#!/usr/bin/env bash

curl --request POST http://localhost:8207/concurrent/lost-updates \
  --header 'Content-Type: application/json' \
  --data '{"threads":8,"incrementsPerThread":50000}'
echo

curl --request GET 'http://localhost:8207/concurrent/null-keys'
echo

curl --request GET 'http://localhost:8207/concurrent/unmodifiable'
echo
