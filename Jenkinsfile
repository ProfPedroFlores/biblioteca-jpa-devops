pipeline {

    agent any

    environment {
        MYSQL_ROOT_PASSWORD = 'root'
        MYSQL_DATABASE = 'biblioteca_jpa'

        DB_URL = 'jdbc:mysql://mysql:3306/biblioteca_jpa'
        DB_USER = 'root'
        DB_PASSWORD = 'root'
    }

    stages {

        stage('Checkout') {
            steps {
                echo 'Baixando o código do GitHub...'
                checkout scm
            }
        }

        stage('Build Maven') {
            steps {
                echo 'Compilando a aplicação Java...'
                bat 'mvn clean package'
            }
        }

        stage('Docker Build') {
            steps {
                echo 'Construindo a imagem Docker...'
                bat 'docker build -t biblioteca-jpa .'
            }
        }

        stage('Deploy com Docker Compose') {
            steps {
                echo 'Subindo aplicação e banco de dados...'

                bat 'docker compose down'
                bat 'docker compose up -d --build'
            }
        }

        stage('Logs da Aplicação') {
            steps {
                echo 'Aguardando a execução da aplicação...'

                sleep time: 30, unit: 'SECONDS'

                echo 'Exibindo o resultado da aplicação Java...'

                bat 'docker compose logs app'
            }
        }

        stage('Verificar Containers') {
            steps {
                echo 'Containers criados pelo Docker Compose:'

                bat 'docker compose ps'
            }
        }
    }

    post {

        success {
            echo 'Pipeline executada com sucesso!'
        }

        failure {
            echo 'A pipeline apresentou erro.'
        }
    }
}