#!/usr/bin/env bash

curl --request GET 'http://localhost:8308/users/u-1/optional'
echo

curl --request GET 'http://localhost:8308/users/u-9/optional'
echo

curl --request GET 'http://localhost:8308/users/u-9'
echo

curl --request GET 'http://localhost:8308/cost/benchmark?iterations=100000'
echo
