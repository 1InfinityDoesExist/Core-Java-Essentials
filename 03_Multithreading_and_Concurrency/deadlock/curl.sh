#!/usr/bin/env bash

curl --request POST 'http://localhost:8408/deadlock/demo'
echo

curl --request POST 'http://localhost:8408/deadlock/fixed'
echo
