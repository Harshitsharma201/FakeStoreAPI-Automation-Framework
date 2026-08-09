pipeline {
    agent any

    // 1. Adds the drop-down parameter for environment selection in Jenkins UI
    parameters {
        choice(
            name: 'ENVIRONMENT',
            choices: ['qa', 'stage', 'prod'],
            description: 'Select target environment for API automation execution'
        )
    }

    tools {
        maven 'maven-3.9.9'
        jdk 'JDK-17'
    }

    // 2. Secret Credentials bound from Jenkins Credentials store
    environment {
        APP_USER = credentials('DEFAULT_APP_USERNAME')
        APP_PASS = credentials('DEFAULT_APP_PASSWORD')
    }

    stages {
        stage('Checkout') {
            steps {
                echo "Checking out source code from GitHub..."
                checkout scm
            }
        }

        stage('Compile & Build') {
            steps {
                echo "Compiling Java classes..."
                bat 'mvn clean compile'
            }
        }

        stage('Run API & Security Tests') {
            steps {
                echo "Executing TestNG Test Suite on environment: ${params.ENVIRONMENT}..."
                // 3. Passes -Denv choice and overrides defaultUsername/defaultPassword with Jenkins secrets
                bat 'mvn test -Denv=${params.ENVIRONMENT} -DdefaultUsername=%APP_USER% "-DdefaultPassword=%APP_PASS%"'
            }
        }
    }

    post {
        always {
            echo 'Archiving TestNG Surefire Reports...'
            junit allowEmptyResults: true, testResults: '**/target/surefire-reports/*.xml'

            echo 'Generating Allure Report...'
            // 4. Generates interactive Allure HTML report inside Jenkins
            allure includeProperties: false, 
                   jdk: '', 
                   commandline: 'Allure 2.x', 
                   results: [[path: 'target/allure-results']]
        }
        success {
            echo 'API Automation Suite Executed Successfully!'
        }
        failure {
            echo 'API Automation Suite Failed! Check console output for details.'
        }
    }
}