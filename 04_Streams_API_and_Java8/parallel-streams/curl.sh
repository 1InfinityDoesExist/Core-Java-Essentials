#!/usr/bin/env bash

curl 'http://localhost:8506/parallel/prime-count?limit=1000000'
echo
curl 'http://localhost:8506/parallel/unsafe?limit=500000'
echo
curl http://localhost:8506/parallel/ordering
echo
