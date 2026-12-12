#!/usr/bin/env bash

curl --request GET 'http://localhost:8403/visibility/plain-flag'
echo

curl --request GET 'http://localhost:8403/visibility/volatile-flag'
echo
