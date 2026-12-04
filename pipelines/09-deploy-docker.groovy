pipeline {
    agent any


    environment {
        APP_NAME = "supermario-${BUILD_NUMBER}"
        APP_PORT = '8600'
        APP_IMAGE = 'pengbai/docker-supermario'
    }

    stages{
        stage('Subindo com docker run'){
            steps{
                sh '''
                   docker run -d --name ${APP_NAME} -p ${APP_PORT}:8080 ${APP_IMAGE}
                   docker ps --filter name=${APP_NAME}
                '''    
            }
        }
        stage('Testando a aplicação'){
            steps{
                timeout(time: 2, unit: 'MINUTES'){
                    sh 'until curl -fs http://localhost:${APP_PORT} > /dev/null; do sleep 3; done'
                }
                sh 'curl -s -o /dev/null -w "HTTP %{http_code}\\n" http://localhost:${APP_PORT}/'
            }
        }
        stage('Hora de Jogar'){
            steps{
                echo "Acesse http://192.168.88.10:${APP_PORT} para jogar o Super Mario"
                timeout(time: 10, unit: 'MINUTES'){
                    input message: 'Terminou de de jogar? A aplicação será removido.', ok: 'Remover'
                }
            }
        }
    }
    post{
        always{
            sh '''
                docker logs --tail 20 ${APP_NAME} || true
                docker rm -f ${APP_NAME} || true
            '''
        }
    }
}