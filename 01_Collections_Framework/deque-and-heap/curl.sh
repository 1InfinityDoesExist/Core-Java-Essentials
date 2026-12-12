#!/usr/bin/env bash

curl --request POST http://localhost:8204/deque/stack \
  --header 'Content-Type: application/json' \
  --data '{"items":["page-home","page-search","page-product","page-cart"]}'
echo

curl --request POST http://localhost:8204/deque/queue \
  --header 'Content-Type: application/json' \
  --data '{"items":["job-1","job-2","job-3","job-4"]}'
echo

curl --request POST http://localhost:8204/heap/top-k \
  --header 'Content-Type: application/json' \
  --data '{"values":[7,2,9,4,11,1,8,6,3],"k":3}'
echo
