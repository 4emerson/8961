properties([
    parameters([
        choice(name: 'AMBIENTE', choices: ['DEV', 'HOMOLOG', 'PRODUCTION'], description: 'Escolha o ambiente para executar o pipeline'),
        booleanParam(name: 'CRIAR', defaultValue: true, description: 'Criar ou não o arquivo')
    ])
])

node {
    stage('Somente se Criar'){
        if (params.CRIAR){
            echo "CRIAR marcado"
        } else{
            echo "Stage ignorado: CRIAR desmarcado"
        }
    }
    stage('Somente em PRODUCTION'){
        if (params.CRIAR && params.AMBIENTE == 'PRODUCTION'){
            echo "CRIAR marcado e AMBIENTE = PRODUCTION"
        } else{
            echo "Stage ignorado: requer CRIAR marcado e AMBIENTE = PRODUCTION"
        }
    }
    stage('HOMOLOG ou PRODUCTION'){
        if (params.AMBIENTE in ['HOMOLOG', 'PRODUCTION']){
            echo "Ambiente: ${params.AMBIENTE}"
        } else{
            echo "Stage ignorado: AMBIENTE = ${params.AMBIENTE}"
        }
    }
}
