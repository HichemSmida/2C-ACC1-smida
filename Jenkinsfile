pipeline {
  agent any
  triggers { githubPush() }
  environment {
    IMAGE = 'hichemu/smidahichem_2c-acc1_gestionprojets'
  }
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
    stage('Docker Build') {
      steps {
        dir('backend') {
          sh 'docker build -t $IMAGE:$BUILD_NUMBER -t $IMAGE:latest .'
        }
      }
    }
    stage('Docker Push') {
      steps {
        withCredentials([usernamePassword(credentialsId: 'dockerhub', usernameVariable: 'DH_USER', passwordVariable: 'DH_PASS')]) {
          sh 'echo $DH_PASS | docker login -u $DH_USER --password-stdin'
          sh 'docker push $IMAGE:$BUILD_NUMBER'
          sh 'docker push $IMAGE:latest'
        }
      }
    }
    stage('Deploy to Kubernetes') {
      steps {
        sh 'kubectl apply -f k8s/'
        sh 'kubectl set image deployment/spring spring=$IMAGE:$BUILD_NUMBER'
        sh 'kubectl rollout status deployment/spring --timeout=180s'
      }
    }
    stage('Test Deployment') {
      steps {
        retry(12) {
          sleep 10
          sh 'curl -sf http://$(kubectl get node minikube -o jsonpath="{.status.addresses[0].address}"):30080/projet/all'
        }
      }
    }
  }
}
