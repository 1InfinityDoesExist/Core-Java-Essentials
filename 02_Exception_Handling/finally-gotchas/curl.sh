#!/usr/bin/env bash

curl --request GET 'http://localhost:8305/finally/return-override'
echo

curl --request GET 'http://localhost:8305/finally/throw-masks'
echo

curl --request GET 'http://localhost:8305/finally/always-runs'
echo
