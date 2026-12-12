#!/usr/bin/env bash

curl --request POST http://localhost:8203/maps/lru \
  --header 'Content-Type: application/json' \
  --data '{"capacity":3,"operations":[
    {"type":"put","key":"a","value":"1"},
    {"type":"put","key":"b","value":"2"},
    {"type":"put","key":"c","value":"3"},
    {"type":"get","key":"a"},
    {"type":"put","key":"d","value":"4"}]}'
echo

curl --request GET 'http://localhost:8203/maps/linkedhashmap/order?keys=delhi,mumbai,chennai,kolkata,pune'
echo

curl --request GET 'http://localhost:8203/maps/treemap/navigate?keys=540,600,660,780,900&query=630'
echo
