#!/usr/bin/env bash

curl http://localhost:8503/flatmap/all-items
echo
curl http://localhost:8503/flatmap/distinct-skus
echo
curl http://localhost:8503/flatmap/total-units
echo
curl http://localhost:8503/flatmap/expand
echo
