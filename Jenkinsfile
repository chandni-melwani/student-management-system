pipeline {
    agent any

    tools {
        jdk 'JDK17'
        maven 'Maven3'
    }

    environment {
        DOCKER_IMAGE = "chandni2308/student-management"
        DOCKER_TAG = "v3"
        DOCKER_CREDENTIALS_ID = "dockerhub-credentials"
        CONTAINER_NAME = "student-management-v3"
        HOST_PORT = "8084"
        CONTAINER_PORT = "8081"
    }

    stages {

        stage('Verify Docker Access') {
            steps {
                bat 'docker --version'
                bat 'docker info'
            }
        }

        stage('Checkout Code') {
            steps {
                git branch: 'v3',
                    url: 'https://github.com/chandni-melwani/student-management-system.git'
            }
        }

        stage('Build with Maven') {
            steps {
                bat 'mvn clean package -DskipTests'
            }
        }

        stage('Run Tests') {
            steps {
                bat 'mvn test'
            }
        }

        stage('Build Docker Image') {
            steps {
                bat "docker build -t %DOCKER_IMAGE%:%DOCKER_TAG% ."
            }
        }

        stage('Push Docker Image') {
            steps {
                script {
                    docker.withRegistry('https://index.docker.io/v1/', DOCKER_CREDENTIALS_ID) {
                        bat "docker push %DOCKER_IMAGE%:%DOCKER_TAG%"
                    }
                }
            }
        }

        stage('Deploy Container') {
            steps {
                bat """
                docker stop %CONTAINER_NAME% || exit 0
                docker rm %CONTAINER_NAME% || exit 0
                docker run -d -p %HOST_PORT%:%CONTAINER_PORT% --name %CONTAINER_NAME% %DOCKER_IMAGE%:%DOCKER_TAG%
                """
            }
        }
    }

    post {
        success {
            echo 'Pipeline executed successfully! Student Management System v3 deployed.'
        }
        failure {
            echo 'Pipeline failed. Check the console output.'
        }
    }
}