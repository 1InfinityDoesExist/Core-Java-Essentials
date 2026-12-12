#!/usr/bin/env bash

curl --request GET 'http://localhost:8306/parse?kind=number'
echo

curl --request GET 'http://localhost:8306/parse?kind=array'
echo

curl --request GET 'http://localhost:8306/parse?kind=divide'
echo

curl --request GET 'http://localhost:8306/parse?kind=null'
echo
