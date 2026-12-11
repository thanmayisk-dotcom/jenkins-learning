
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
                sh 'javac Hello.java Calculator.java CalculatorTest.java'
            }
        }

        stage('Run Hello Program') {
            steps {
                sh 'java Hello'
            }
        }

        stage('Run Calculator Test') {
            steps {
                sh 'java CalculatorTest'
            }
        }
    }

    post {
        always {
            echo 'Pipeline execution finished.'
        }

        success {
            echo 'SUCCESS: Java build and tests completed!'
        }

        failure {
            echo 'FAILURE: Check the build logs.'
        }
    }
}
