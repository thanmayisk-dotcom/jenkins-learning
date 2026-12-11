
pipeline {
    agent any

    environment {
        PROJECT_NAME = 'Jenkins Learning'
        VERSION = '1.0'
    }

    stages {
        stage('Start') {
            steps {
                echo "Starting ${PROJECT_NAME} version ${VERSION}"
            }
        }

        stage('Check Java') {
            steps {
                sh 'java -version'
                sh 'javac -version'
            }
        }

        stage('Compile') {
            steps {
                sh 'javac Hello.java'
            }
        }

        stage('Run Java Program') {
            steps {
                sh 'java Hello'
            }
        }
    }

    post {
        always {
            echo 'Pipeline execution finished.'
        }

        success {
            echo 'Java program built and executed successfully!'
        }

        failure {
            echo 'Build failed. Check the console output.'
        }
    }
}

