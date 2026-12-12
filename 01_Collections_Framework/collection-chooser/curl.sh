#!/usr/bin/env bash

curl --request POST http://localhost:8208/choose \
  --header 'Content-Type: application/json' \
  --data '{"shape":"map","ordering":"sorted","threadSafe":false,"priority":false,"accessPattern":""}'
echo

curl --request POST http://localhost:8208/choose \
  --header 'Content-Type: application/json' \
  --data '{"shape":"map","ordering":"none","threadSafe":true,"priority":false,"accessPattern":""}'
echo

curl --request POST http://localhost:8208/choose \
  --header 'Content-Type: application/json' \
  --data '{"shape":"list","ordering":"insertion","threadSafe":false,"priority":false,"accessPattern":"ends"}'
echo

curl --request GET 'http://localhost:8208/choose/catalog'
echo
