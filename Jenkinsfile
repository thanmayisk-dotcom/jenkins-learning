
pipeline {
    agent any

    environment {
        PROJECT_NAME = 'Jenkins Learning'
        VERSION = '1.0'
    }

    stages {
        stage('Start') {
            steps {
                echo '===== BUILD STARTED ====='
                echo "Project: ${PROJECT_NAME}"
                echo "Version: ${VERSION}"
            }
        }

        stage('Build') {
            steps {
                echo "Building ${PROJECT_NAME}..."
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
