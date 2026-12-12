#!/usr/bin/env bash

curl --request POST http://localhost:8406/executor/submit \
  --header 'Content-Type: application/json' \
  --data '{"values":[1,2,3,4,5,6,7,8]}'
echo

curl --request GET 'http://localhost:8406/completable-future/pipeline'
echo

curl --request GET 'http://localhost:8406/pool/fill-order'
echo
