#!/bin/sh
docker run -d -p 9706:80 -e SERVER_URL=http://192.168.57.128:8080 --name medical-front --restart=always medical-front:1.0
