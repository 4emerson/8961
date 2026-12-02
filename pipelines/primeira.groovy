pipeline {
    agent any

    stages{
        stage('Variaveis de Ambiente'){
            steps{
                sh 'printenv | sort'
            }
        }
    }
    post{
       always{
            echo 'Finalizando o pipeline'
        }
        success{
            echo 'Pipeline finalizado com sucesso'
        }
        failure{
            echo 'Pipeline finalizado com falha'
        }

    }
}