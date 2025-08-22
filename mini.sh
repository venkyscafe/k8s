#!/usr/bin/env bash

_name="mini"
#minikube --cpus=no-limit --memory=no-limit --mount --mount-string=/home/ubuntu/jenkins/jenkins_bkup/jenkins_home:/mnt/jenkins_home --profile=${_name} start
minikube --nodes 1 --cpus=2 --memory=2200mb --profile=${_name} start
minikube profile ${_name}
