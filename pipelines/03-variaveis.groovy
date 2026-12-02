pipeline {
    agent any

    environment{
        DIR_REPO = 'repo'
        IMAGE_NAME = 'course-catalog'
        IMAGE_TAG = "0.${BUILD_NUMBER}"
        CONTAINER_NAME = "${IMAGE_NAME}:${IMAGE_TAG}"
    }

    stages{
        stage('Variveis do Pipeline'){
            steps{
                echo "DIR_REPO = ${DIR_REPO}"
                echo "IMAGE_NAME = ${IMAGE_NAME}"
                echo "CONTAINER_NAME = ${env.CONTAINER_NAME}"

            }
        }
        stage('Variaveis do Jenkis'){
            steps{
                echo "BUILD_NUMBER = ${BUILD_NUMBER}"
                echo "JOB = ${JOB_NAME}"
                echo "URL = ${env.BUILD_URL}"
                echo "WORKSPACE = ${env.WORKSPACE}"
            }
        }

        stage('Variaveis do estagio'){
            environment{
                AMBIENTE = 'homolog'
                IMAGE_NAME = 'course-catalog-homolog'
            }
            steps{
                sh 'echo "Imagem $CONTAINER_NAME será implantada no ambiente $AMBIENTE"'
                sh 'echo "Sobreescrevendo a variavel IMAGE_NAME do pipeline para ${IMAGE_NAME} no stage"'
            }
        }

    }

}