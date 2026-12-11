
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

        stage('Main Branch Check') {
            when {
                branch 'main'
            }
            steps {
                echo 'This build is running on the main branch!'
            }
        }

        stage('Finish') {
            steps {
                echo 'BUILD COMPLETED SUCCESSFULLY!'
            }
        }
    }

    post {
        always {
            echo 'Pipeline execution finished.'
        }

        success {
            echo 'SUCCESS: Pipeline completed successfully!'
        }

        failure {
            echo 'FAILURE: Please check the build logs.'
        }
    }
}
