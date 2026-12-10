pipeline {
    agent any

    stages {
        stage('Start') {
            steps {
                echo '===== BUILD STARTED ====='
            }
        }

        stage('Build') {
            steps {
                echo 'Building My Java Project...'
                echo 'Checking Git, Java and Gradle...'
            }
        }

        stage('Test') {
            steps {
                echo 'Running tests...'
            }
        }

        stage('Finish') {
            steps {
                echo 'BUILD COMPLETED SUCCESSFULLY!'
            }
        }
    }
}