def call(String server, String name, String key) {
    withSonarQubeEnv(server) {
        sh "\$SONAR_HOME/bin/sonar-scanner -Dsonar.projectName=${name} -Dsonar.projectKey=${key}"
    }
}
