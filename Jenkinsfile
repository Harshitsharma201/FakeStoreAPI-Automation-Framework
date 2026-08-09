pipeline {
    agent any

    tools {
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
                // Changed 'sh' to 'bat' for Windows environment
                bat 'mvn clean compile'
            }
        }

        stage('Run API & Security Tests') {
            steps {
                echo 'Executing TestNG Test Suite...'
                // Changed 'sh' to 'bat' for Windows environment
                bat 'mvn test'
            }
        }
    }

    post {
        always {
            echo 'Archiving TestNG Surefire Reports...'
            // allowEmptyResults prevents pipeline failure if test execution is aborted early
            junit allowEmptyResults: true, testResults: '**/target/surefire-reports/*.xml'
        }
        success {
            echo 'API Automation Suite Executed Successfully!'
        }
        failure {
            echo 'API Automation Suite Failed! Check console output for details.'
        }
    }
}