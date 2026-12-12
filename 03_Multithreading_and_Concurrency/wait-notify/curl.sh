#!/usr/bin/env bash

curl --request POST http://localhost:8405/producer-consumer/wait-notify \
  --header 'Content-Type: application/json' \
  --data '{"capacity":2,"items":["order-1","order-2","order-3","order-4","order-5"]}'
echo

curl --request POST http://localhost:8405/producer-consumer/blocking-queue \
  --header 'Content-Type: application/json' \
  --data '{"capacity":2,"items":["order-1","order-2","order-3","order-4","order-5"]}'
echo
