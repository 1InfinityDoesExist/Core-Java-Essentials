#!/usr/bin/env bash

curl --request GET 'http://localhost:8205/iterator/cme'
echo

curl --request GET 'http://localhost:8205/iterator/fix/iterator-remove'
echo

curl --request GET 'http://localhost:8205/iterator/fix/remove-if'
echo

curl --request GET 'http://localhost:8205/iterator/fix/copy-on-write'
echo
