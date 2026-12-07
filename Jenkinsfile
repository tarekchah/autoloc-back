pipeline {
    agent any

    // Mêmes noms que dans Manage Jenkins > Tools (Atelier 3)
    tools {
        jdk   'JDK21'
        maven 'M3'
    }

    // 1) Détecter le push GitHub : le webhook GitHub appelle Jenkins,
    //    qui lance un build dès qu'un commit est poussé.
    triggers {
        githubPush()
    }

    options {
        buildDiscarder(logRotator(numToKeepStr: '10'))
    }

    stages {
        // 2) Récupérer le projet depuis GitHub
        stage('Checkout') {
            steps {
                checkout scm
                sh 'git log -1 --oneline'
            }
        }

        // 3) Lancer les tests unitaires (services, Mockito : pas besoin de base de données)
        stage('Tests unitaires') {
            steps {
                // jacoco:report produit target/site/jacoco/jacoco.xml (couverture lue par SonarQube)
                sh "mvn -B clean test jacoco:report -Dtest='tn.esprit.autoloc.service.*Test' -Dsurefire.failIfNoSpecifiedTests=false"
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }

        // 4) Analyse de la qualité du code (Atelier 6)
        //    withSonarQubeEnv injecte l'URL et le token du serveur 'SonarQube'
        //    déclaré dans Manage Jenkins > System : aucun token dans le code.
        stage('SonarQube') {
            steps {
                withSonarQubeEnv('SonarQube') {
                    sh 'mvn -B sonar:sonar'
                }
            }
        }

        // 5) Attendre le verdict du Quality Gate (envoyé par le webhook SonarQube)
        //    S'il échoue, le pipeline s'arrête : pas de livrable.
        stage('Quality Gate') {
            steps {
                timeout(time: 5, unit: 'MINUTES') {
                    waitForQualityGate abortPipeline: true
                }
            }
        }

        // 6) Créer le livrable (.jar) sous le dossier target
        stage('Livrable') {
            steps {
                sh 'mvn -B package -DskipTests'
                sh 'ls -lh target/*.jar'
                archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
            }
        }

        // 7) Construire l'image Docker du livrable
        stage('Build image Docker') {
            steps {
                withCredentials([usernamePassword(credentialsId: 'dockerhub',
                        usernameVariable: 'DH_USER', passwordVariable: 'DH_PASS')]) {
                    sh 'docker build -t $DH_USER/autoloc-api:${BUILD_NUMBER} -t $DH_USER/autoloc-api:latest .'
                }
            }
        }

        // 8) Pousser l'image sur DockerHub
        stage('Push DockerHub') {
            steps {
                withCredentials([usernamePassword(credentialsId: 'dockerhub',
                        usernameVariable: 'DH_USER', passwordVariable: 'DH_PASS')]) {
                    sh 'echo "$DH_PASS" | docker login -u "$DH_USER" --password-stdin'
                    sh 'docker push $DH_USER/autoloc-api:${BUILD_NUMBER}'
                    sh 'docker push $DH_USER/autoloc-api:latest'
                }
            }
            post {
                always { sh 'docker logout || true' }
            }
        }
    }

    post {
        success { echo 'Pipeline OK : tests verts, livrable dans target/' }
        failure { echo 'Pipeline en échec : voir la Console Output' }
    }
}
