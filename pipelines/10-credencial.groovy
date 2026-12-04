pipeline {
    agent any

    stages {
        stage('Com withCredentials'){
            steps{
                withCredentials([usernamePassword(credentialsId: 'ci_docker', usernameVariable: 'NEXUS_USER', passwordVariable: 'NEXUS_PASSWORD')]){
                    sh '''
                        echo "Username: ${NEXUS_USER}"
                        echo " a senha do do nexus tem ${#NEXUS_PASSWORD} caracteres"
                        echo "Password: ${NEXUS_PASSWORD}"
                    '''
                }
            }
        }
    }
}