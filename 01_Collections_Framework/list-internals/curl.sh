#!/usr/bin/env bash

curl --request GET 'http://localhost:8201/lists/arraylist/growth?additions=100'
echo

curl --request GET 'http://localhost:8201/lists/arraylist/insert-cost?size=1000&index=0'
echo

curl --request GET 'http://localhost:8201/lists/arraylist/insert-cost?size=1000&index=1000'
echo

curl --request GET 'http://localhost:8201/lists/access?size=1000&index=999'
echo
