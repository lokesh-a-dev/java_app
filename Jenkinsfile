pipeline {

    agent any

    environment {
        IMAGE_NAME = "java_app_local:latest"
        CONTAINER_NAME = "java_app_test"
    }

    stages {

        stage('Clone Source') {
            steps {
                sh '''
                echo "Current directory:"
                pwd
                ls -l
                '''
            }
        }

        stage('Build Docker Image') {
            steps {
                sh '''
                echo "Building Docker image..."
                docker build -t $IMAGE_NAME .
                '''
            }
        }

        stage('Run Container') {
            steps {
                sh '''
                echo "Running container..."
                docker stop $CONTAINER_NAME || true
                docker rm $CONTAINER_NAME || true
                docker run -d --name $CONTAINER_NAME $IMAGE_NAME
                '''
            }
        }

        stage('Test Container') {
            steps {
                sh '''
                echo "Waiting for container..."
                sleep 3
                echo "Container logs:"
                docker logs $CONTAINER_NAME
                '''
            }
        }

        stage('Validation') {
            steps {
                script {

                    def output = sh(
                        script: "docker logs $CONTAINER_NAME",
                        returnStdout: true
                    )

                    if(output.contains("Application Started")) {

                        echo "BUILD SUCCESS"
                        echo output

                    } else {

                        error("BUILD FAILED")

                    }

                }
            }
        }

    }

    post {
        always {
            sh '''
            docker stop $CONTAINER_NAME || true
            docker rm $CONTAINER_NAME || true
            '''
        }
    }

}
