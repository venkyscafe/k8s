podTemplate(yaml: '''
    apiVersion: v1
    kind: Pod
    spec:
      containers:
        - name: mvn
          image: maven
          command:
            - sleep
          args:
            - infinity
        - name: mvn3-8
          image: maven:3.8
          command:
            - sleep
          args:
            - infinity
        - name: git
          image: bitnami/git
          command:
            - cat
          tty: true
    ''',
    containers: [
        containerTemplate(name: 'node', image: 'node', command: 'sleep', args: 'infinity'),
        containerTemplate(name: 'python', image: 'python', command: 'sleep', args: 'infinity'),
        containerTemplate(name: 'dotnet', image: 'mcr.microsoft.com/dotnet/sdk', command: 'cat', ttyEnabled: true)
    ]
)

{
    node (POD_LABEL) {
        git branch: 'master', url: 'https://github.com/g0t4/course-jenkins-k8s.git'

        stage ('build-info') {
                container ('git') {
                    sh 'git --version'
                    sh 'pwd'
                    sh 'ls -la'
                    sh 'echo 12.4 > buildinfo.txt'
                }
        }

        stage ('maven tools') {
            container ('mvn') {
                echo POD_CONTAINER
                sh 'mvn --version'
            }
            container ('mvn3-8') {
                echo POD_CONTAINER
                sh 'mvn -version'
            }
        }

        stage ('other') {
            parallel (
                'node': {
                    container ('node') {
                        sh 'node --version'
                    }
                },
                'python': {
                    container ('python') {
                        sh 'python --version'
                        sh 'pip --version'
                    }
                },
                'dotnet': {
                    container ('dotnet') {
                        sh 'dotnet --version'
                        sh 'dotnet --list-runtimes'
                        sh 'pwd'
                        sh 'ls'
                        sh 'cat buildinfo.txt'
                    }
                }
            )
        }
    }
}