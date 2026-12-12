

pipeline {
    agent any

    environment {
        PATH+MAVEN = '/opt/homebrew/bin'
    }

    stages {
        stage('Start') {
            steps {
                echo 'Starting Jenkins Maven Pipeline!'
            }
        }

        stage('Check Maven') {
            steps {
                sh 'mvn -version'
            }
        }

        stage('Build and Test') {
            steps {
                sh 'mvn clean test'
            }
        }
    }

    post {
        always {
            junit allowEmptyResults: true,
                  testResults: 'target/surefire-reports/*.xml'
            echo 'Pipeline execution finished.'
        }

        success {
            echo 'SUCCESS: All Maven tests passed!'
        }

        failure {
            echo 'FAILURE: Check the build logs.'
        }
    }
}
