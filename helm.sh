#!/usr/bin/env bash

_name="helm"
#minikube --cpus=no-limit --memory=no-limit --mount --mount-string=/home/ubuntu/jenkins/jenkins_bkup/jenkins_home:/mnt/jenkins_home --profile=${_name} start
minikube --nodes 1 --cpus=no-limit --memory=no-limit --profile=${_name} start
minikube profile ${_name}