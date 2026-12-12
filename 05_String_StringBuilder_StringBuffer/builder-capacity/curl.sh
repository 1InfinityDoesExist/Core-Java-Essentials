#!/usr/bin/env bash

curl 'http://localhost:8605/capacity/growth?chars=100'
echo
curl 'http://localhost:8605/capacity/presized?capacity=1000&chars=1000'
echo
