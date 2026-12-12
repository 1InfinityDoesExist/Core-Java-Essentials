#!/usr/bin/env bash

curl --request GET 'http://localhost:8302/resources/close-order'
echo

curl --request GET 'http://localhost:8302/resources/suppressed'
echo

curl --request GET 'http://localhost:8302/resources/old-finally-masking'
echo
