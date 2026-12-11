pipeline {
  agent any
  triggers { githubPush() }
  stages {
    stage('Checkout') {
      steps { checkout scm }
    }
    stage('Build & Test') {
      steps { dir('backend') { sh 'mvn clean verify' } }
      post { always { junit 'backend/target/surefire-reports/*.xml' } }
    }
  }
}
