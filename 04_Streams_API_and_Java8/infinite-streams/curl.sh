#!/usr/bin/env bash

curl 'http://localhost:8508/infinite/naturals?n=10'
echo
curl 'http://localhost:8508/infinite/fibonacci?n=10'
echo
curl 'http://localhost:8508/infinite/backoff?steps=6'
echo
curl 'http://localhost:8508/infinite/tokens?n=5'
echo
