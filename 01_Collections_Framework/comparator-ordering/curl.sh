#!/usr/bin/env bash

curl --request GET 'http://localhost:8206/sort/employees?by=name'
echo

curl --request GET 'http://localhost:8206/sort/employees?by=salary-desc'
echo

curl --request GET 'http://localhost:8206/sort/employees?by=department-then-salary'
echo

curl --request GET 'http://localhost:8206/sort/overflow-trap'
echo
