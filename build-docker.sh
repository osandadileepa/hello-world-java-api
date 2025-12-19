#!/bin/bash
./gradlew bootJar
docker build -t hello-world-java:latest .
