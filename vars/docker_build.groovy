def call(String project, String tag, String user) {
    sh "docker build -t ${user}/${project}:${tag} ."
}
