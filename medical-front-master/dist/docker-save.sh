#!/bin/sh
docker save medical-front:1.0 | gzip > medical-front:1.0.tar.gz
