#!/usr/bin/env bash

curl --request GET 'http://localhost:8304/orders/ORD-1'
echo

curl --request GET 'http://localhost:8304/orders/ORD-99'
echo

curl --request GET 'http://localhost:8304/orders/ORD-99?dropCause=true'
echo
