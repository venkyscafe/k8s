helm upgrade --install jenkins-service jenkins-chart/jenkins \
    --values additional-plugins.yaml \
    --values pass.yaml \
    --values darktheme.yaml \
    --values jenkins-url.yaml \
    --values jenkins-pvc.yaml \
    --values values.yaml \
    -f secret.yaml
    # --description 'deploy.sh' \
    # --values initscripts-disable-script-security.yaml \
    # --values configscripts-versions-job.yaml \
    # --values configscripts-welcome-message.yaml