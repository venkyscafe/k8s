helm upgrade --install -n jenkins jenkins1 jenkins/jenkins -n jenkins --create-namespace \
    --description 'deploy.sh' \
    --values additional-plugins.yaml \
    --values pass.yaml \
    --values darktheme.yaml \
    --values jenkins-url.yaml \
    --values initscripts-disable-script-security.yaml \
    --values configscripts-versions-job.yaml \
    --values configscripts-welcome-message.yaml
