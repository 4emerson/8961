pipeline {
    agent any

    parameters {
        choice(name: 'AMBIENTE', choices: ['DEV', 'HOMOLOG', 'PRODUCTION'], description: 'Escolha o ambiente para executar o pipeline')
        booleanParam(name: 'CRIAR', defaultValue: true, description: 'Criar ou não o arquivo')

    }


    stages{
        stage('Somente se Criar'){
            when{
                expression { params.CRIAR }
            }
            steps{
                echo "CRIAR marcado"
            }
        }
        stage('Somente em PRODUCTION'){
            when{
                allOf {
                    expression { params.CRIAR }
                    environment name: 'AMBIENTE', value: 'PRODUCTION'

                }
            }
            steps{
                echo "CRIAR marcado e AMBIENTE = PRODUCTION"
            }
        }
        stage('HOMOLOG ou PRODUCTION'){
            when{
                anyOf {
                    environment name: 'AMBIENTE', value: 'HOMOLOG'
                    environment name: 'AMBIENTE', value: 'PRODUCTION'

                }
            }
            steps{
                echo "Ambiente: ${params.AMBIENTE}"
            }
        }
        
    }
}