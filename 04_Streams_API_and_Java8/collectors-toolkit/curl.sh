#!/usr/bin/env bash

curl http://localhost:8502/analytics/by-category
echo
curl 'http://localhost:8502/analytics/partition?threshold=5000'
echo
curl http://localhost:8502/analytics/region-counts
echo
curl http://localhost:8502/analytics/catalog-line
echo
curl http://localhost:8502/analytics/quantity-summary
echo
