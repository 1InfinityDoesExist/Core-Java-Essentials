#!/usr/bin/env bash

curl --request POST http://localhost:8303/accounts/transfer \
  --header 'Content-Type: application/json' \
  --data '{"from":"ACC-1","to":"ACC-2","amount":250.00}'
echo

curl --request POST http://localhost:8303/accounts/transfer \
  --header 'Content-Type: application/json' \
  --data '{"from":"ACC-2","to":"ACC-1","amount":999999.00}'
echo

curl --request POST http://localhost:8303/accounts/transfer \
  --header 'Content-Type: application/json' \
  --data '{"from":"ACC-9","to":"ACC-1","amount":10.00}'
echo

curl --request GET 'http://localhost:8303/accounts/ACC-1'
echo
