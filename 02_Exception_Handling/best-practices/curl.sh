#!/usr/bin/env bash

curl --request GET 'http://localhost:8307/process/swallowed'
echo

curl --request GET 'http://localhost:8307/process/surfaced?amount=100.00'
echo

curl --request GET 'http://localhost:8307/process/surfaced?amount=-10.00'
echo

curl --request GET 'http://localhost:8307/logging/anti-pattern'
echo

curl --request GET 'http://localhost:8307/logging/correct'
echo
