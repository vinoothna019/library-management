pipeline {
    agent any
    tools { 
        maven 'Maven 3.x'
    }

    stages {
        stage('Checkout'){
            steps {
                checkout scm
            }
        }

        stage('Build & Test'){
            steps {
                sh 'mvn clean test'
            }
        }
        stage('Package'){
            steps {
                sh 'mvn package -DskipTests'
            }
        }
    }
    post {
        success {
            echo 'Build and Testing successful!'
        }
        failure {
            echo 'Build failed. Check the logs and Cassandra connection.'
        }
    }
}