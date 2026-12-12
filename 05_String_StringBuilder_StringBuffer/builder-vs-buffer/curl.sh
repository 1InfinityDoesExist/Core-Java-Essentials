#!/usr/bin/env bash

curl 'http://localhost:8603/builders/thread-safety?threads=8&appendsPerThread=50000'
echo
curl 'http://localhost:8603/builders/perf?appends=5000000'
echo
