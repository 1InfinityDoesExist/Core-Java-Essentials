#!/usr/bin/env bash

curl 'http://localhost:8504/primitives/range-sum?n=100'
echo
curl http://localhost:8504/primitives/stats
echo
curl http://localhost:8504/primitives/max-temperature
echo
curl 'http://localhost:8504/primitives/factorial?n=10'
echo
