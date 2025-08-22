podTemplate (
    name: 'build',
    yaml: '''
    spec:
      termincationGracePeriodSeconds: 2
    ''',
    containers: [containerTemplate(name: 'jdk', image: 'eclipse-temurin', ttyEnabled: true, command: 'sleep', args: 'infinity')]
) {
    node (POD_LABEL) {
        stage ('build-it') {
            echo 'building...'
            sh 'ls -al'
            sh 'echo foo > bar'
            container ('jdk') {
                sh 'java -version'
            }

            podTemplate(name: 'nested') {
                node (POD_LABEL) {
                    echo 'nesting...'
                    sh 'ls -al'
                    sleep 3
                }
            }

            sh 'ls -al'
            sleep 3
        }
    }
}

parallel (
    testA: {
        podTemplate(name: 'test-A') {
            node (POD_LABEL) {
                echo 'testing A...'
                sh 'ls -al'
                sleep 3
            }
        }
    },
    testB: {
        podTemplate(name: 'test-B') {
            node (POD_LABEL) {
                echo 'testing B...'
                sh 'ls -al'
                sleep 10
            }
        }
    },

    failFast: true
)

podTemplate (name: 'capture') {
    node (POD_LABEL) {
        stage ('capture-it') {
            echo 'capturing...'
            sleep 5
        }
    }
}