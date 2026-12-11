pipeline {
  agent any
  triggers { githubPush() }
  stages {
    stage('Checkout') {
      steps { checkout scm }
    }
    stage('Build & Test') {
      steps { dir('backend') { sh 'mvn clean verify' } }
      post {
        always {
          junit 'backend/target/surefire-reports/*.xml'
          jacoco execPattern: 'backend/target/jacoco.exec',
                 classPattern: 'backend/target/classes',
                 sourcePattern: 'backend/src/main/java'
        }
      }
    }
    stage('SonarQube') {
      steps {
        withCredentials([string(credentialsId: 'sonar-token', variable: 'SONAR_TOKEN')]) {
          dir('backend') {
            sh 'mvn org.sonarsource.scanner.maven:sonar-maven-plugin:sonar -Dsonar.projectKey=2C-ACC1-smida -Dsonar.projectName=2C-ACC1-smida -Dsonar.host.url=http://localhost:9000 -Dsonar.token=$SONAR_TOKEN'
          }
        }
      }
    }
  }
}
