#!/usr/bin/env bash

curl --request GET 'http://localhost:8401/threads/run-vs-start'
echo

curl --request GET 'http://localhost:8401/threads/callable?input=9'
echo

curl --request GET 'http://localhost:8401/threads/lifecycle'
echo
