#!/usr/bin/env bash

curl --request GET 'http://localhost:8202/hashmap/spread?key=Ravi'
echo

curl --request GET 'http://localhost:8202/hashmap/buckets?keys=Ravi,Anil,Priya,Kiran,Neha,Arjun'
echo

curl --request GET 'http://localhost:8202/hashmap/treeify?count=12'
echo

curl --request GET 'http://localhost:8202/hashmap/resize?additions=50'
echo

curl --request GET 'http://localhost:8202/hashmap/contract/constant-hashcode?count=1000'
echo

curl --request GET 'http://localhost:8202/hashmap/contract/mutable-key'
echo
