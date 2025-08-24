pipeline {
    agent any

    tools {
        maven 'Maven3'   // Configure Maven in Jenkins → Global Tool Configuration
        jdk 'JDK11'      // Configure JDK in Jenkins
    }

    environment {
        DOCKER_COMPOSE = "docker-compose -f dockerfiles/docker-compose.yml"
    }

    stages {
        stage('Checkout Code') {
            steps {
                git branch: 'main',
                    url: 'https://{use_name}-27:{access_token}@github.com/ajitbbhapse-27/Testing.git'
            }
        }

        stage('Start Selenium Grid') {
            steps {
                sh "${DOCKER_COMPOSE} up -d"
                sh "sleep 10"  // wait for grid to be ready
            }
        }

        stage('Run Tests') {
            steps {
                sh "mvn clean test"
            }
        }

        stage('Stop Selenium Grid') {
            steps {
                sh "${DOCKER_COMPOSE} down"
            }
        }
    }

    post {
        always {
            junit '**/target/surefire-reports/*.xml'   // publish test reports
        }
    }
}
