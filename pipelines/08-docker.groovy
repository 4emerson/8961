pipeline {
    agent none

    stages{
        stage('Agente Docker'){
            agent{
                docker{ image 'python:3.12-slim'}
            }
            steps{
                sh 'python3 --version'
                sh 'cat /etc/os-release | head -n 1'
            }
        }
        stage('Outra imagem'){
            agent{
                docker{ image 'alpine:latest'}
            }
            steps{
                sh 'cat /etc/os-release | head -n 1'
            }
        }
        stage('docker.image().inside'){
            agent any
            steps{
                script{
                    docker.image('python:3.12-slim').inside{
                        sh 'python3 --version'
                        sh 'cat /etc/os-release | head -n 1'
                        sh 'python3 -c "print(2 + 2)"'
                    }
                }
            }
        }
    }
}