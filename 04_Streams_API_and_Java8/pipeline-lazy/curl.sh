#!/usr/bin/env bash

curl http://localhost:8501/pipeline/lazy-trace
echo
curl http://localhost:8501/pipeline/stateful-trace
echo
curl 'http://localhost:8501/pipeline/revenue?category=peripherals'
echo
