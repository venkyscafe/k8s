podTemplate (
    containers: [ containerTemplate (name: 'jdk', image: 'eclipse-temurin:21', command: 'sleep', args: 'infinity')],
    volumes: [ persistentVolumeClaim (claimName: 'shared-maven-repo', mountPath: '/root/.m2/repository')]
)
    
// podTemplate (yaml: '''spec:
//       containers:
//         - name: jdk
//           image: eclipse-temurin:21
//           command:
//             - sleep
//           args:
//             - infinity''')

{ node (POD_LABEL) {
    stage('checkout'){
        sh "pwd && ls -al"
        git branch: "master", url: "https://github.com/g0t4/course-jenkins-k8s-spc.git"
        sh "ls -al"
    }
    stage('package') {
            container ('jdk') {
                sh "ls -al"
                // sh "mvn -version"
                sh "./mvnw package --batch-mode --no-transfer-progress"
                // sleep 1000
            }
        }
    stage ('capture') {
        archiveArtifacts '**/target/*.jar'
        junit '**/target/surefire-reports/TEST*.xml'
        recordCoverage tools: [[parser: 'JACOCO']]
      }
    }
}

// pipeline {
//     agent {
//       kubernetes {
//         yaml '''spec:
//       containers:
//         - name: maven
//           image: maven
//           command:
//             - sleep
//           args:
//             - infinity'''
//       }
//     }

//     stages {
//         stage('Hello') {
//             steps {
//                 container ('maven') {
//                     sh 'mvn -version'
//                 }
//                 echo 'Hello World'
//                 sleep 5
//                 echo 'Half way'
//                 sleep 5
//                 echo 'Ended'
//             }
//         }
//     }
// }