#!/usr/bin/env bash

curl --request GET 'http://localhost:8301/hierarchy/classify?type=IOException'
echo

curl --request GET 'http://localhost:8301/hierarchy/classify?type=NullPointerException'
echo

curl --request GET 'http://localhost:8301/hierarchy/classify?type=OutOfMemoryError'
echo

curl --request POST http://localhost:8301/hierarchy/decide \
  --header 'Content-Type: application/json' \
  --data '{"situation":"config file missing at startup","callerCanRecover":true}'
echo

curl --request GET 'http://localhost:8301/hierarchy/tree'
echo
