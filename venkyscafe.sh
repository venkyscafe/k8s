#!/usr/bin/env bash

minikube --cpus=2 --memory=6144mb --mount --mount-string=/home/ubuntu/jenkins/jenkins_bkup/jenkins_home:/mnt/jenkins_home --profile=venkyscafe start
minikube profile venkyscafe