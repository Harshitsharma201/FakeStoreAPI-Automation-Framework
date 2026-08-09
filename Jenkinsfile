pipeline {
    agent any

    tools {
        // These names must match what you name them in Jenkins -> Tools
        maven 'maven-3.9.9'
        jdk 'JDK-17'
    }

    stages {
        stage('Checkout') {
            steps {
                echo 'Checking out source code from GitHub...'
                checkout scm
            }
        }

        stage('Compile & Build') {
            steps {
                echo 'Compiling Java classes...'
                // Use bat 'mvn clean compile' if your Jenkins node is running on Windows
                sh 'mvn clean compile'
            }
        }

        stage('Run API & Security Tests') {
            steps {
                echo 'Executing TestNG Test Suite...'
                // Use bat 'mvn test' if your Jenkins node is running on Windows
                sh 'mvn test'
            }
        }
    }

    post {
        always {
            echo 'Archiving TestNG Surefire Reports...'
            junit '**/target/surefire-reports/*.xml'
        }
        success {
            echo 'API Automation Suite Executed Successfully!'
        }
        failure {
            echo 'API Automation Suite Failed! Check console output for details.'
        }
    }
}