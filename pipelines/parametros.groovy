pipeline {
    agent any

    parameters {
        choice(name: 'AMBIENTE', choices: ['DEV', 'HOMOLOG', 'PRODUCTION'], description: 'Escolha o ambiente para executar o pipeline')
        string(name: 'ARQUIVO', defaultValue: 'arquivo.txt', description: 'Nome do arquivo a ser processado')
        text(name: 'CONTEUDO', defaultValue: 'Primeira lina', description: 'Conteudo do arquivo a ser processado')
        booleanParam(name: 'CRIAR', defaultValue: true, description: 'Criar ou não o arquivo')
        password(name: 'SENHA', defaultValue: 'qwe123qwe', description: 'Senha de exemplo')
    }


    stages{
        stage('Parametros'){
            steps{
                echo "Ambiente: ${params.AMBIENTE}"
                echo "Arquivo a ser criado : ${params.ARQUIVO}"
                echo "Criar arquivo: ${params.CRIAR}"
                sh 'echo "A senha tem ${#SENHA} caracteres"'
            }
        }
        stage('Criando o arquivo'){
            when{
                expression { params.CRIAR }
            }
            steps{
                writeFile file: params.ARQUIVO, text: params.CONTEUDO
                sh "cat ${params.ARQUIVO}"
            }
        }
    }
}