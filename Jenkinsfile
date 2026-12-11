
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
                echo 'Checking project files...'
            }
        }

        stage('Test') {
            steps {
                echo 'Running automated tests for my project...'
            }
        }

        stage('Finish') {
            steps {
                echo 'BUILD COMPLETED SUCCESSFULLY!'
            }
        }
    }
}
