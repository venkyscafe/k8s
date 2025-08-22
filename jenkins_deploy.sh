helm upgrade --install jenkins-service jenkins-chart/jenkins \
  --values pass.yaml \
  --values darktheme.yaml \
  --values jenkins-url.yaml