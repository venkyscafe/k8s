helm upgrade --install -n jenkins2 jenkins4 jenkins/jenkins -n jenkins2 --create-namespace\
    --description 'deploy.sh' \
    --values additional-plugins.yaml \
    --values pass.yaml \
    # --values darktheme.yaml \
    # --values jenkins-url.yaml \
    # --values initscripts-disable-script-security.yaml \
    # --values configscripts-versions-job.yaml \
    # --values configscripts-welcome-message.yaml
