pipeline {
    agent any

    tools {
        jdk 'JDK17'
        maven 'Maven3'
    }

    environment {
        DOCKER_IMAGE = "chandni2308/student-management"
        DOCKER_TAG = "v1"
        DOCKER_CREDENTIALS_ID = "dockerhub-credentials"
    }

    stages {

        stage('Checkout Code') {
            steps {
                git branch: 'main',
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
                bat '''
                docker stop student-management-container || exit 0
                docker rm student-management-container || exit 0
                docker run -d -p 8083:8081 --name student-management-container %DOCKER_IMAGE%:%DOCKER_TAG%
                '''
            }
        }
    }

    stage('Verify Docker Access') {
    steps {
        bat 'docker --version'
        bat 'docker info'
    }
}

    post {
        success {
            echo 'Pipeline executed successfully!'
        }
        failure {
            echo 'Pipeline failed. Check the console output.'
        }
    }
}
