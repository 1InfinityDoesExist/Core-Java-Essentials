#!/usr/bin/env bash

curl http://localhost:8505/optional/email/u2
echo
curl http://localhost:8505/optional/orelse/u1
echo
curl http://localhost:8505/optional/corporate/u1
echo
curl -i http://localhost:8505/optional/require/u9
echo
