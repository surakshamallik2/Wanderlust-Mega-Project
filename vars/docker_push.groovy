def call(String project, String tag, String user, String credentialsId = 'dockerhubcred') {
    withEnv(["IMAGE_NAME=${user}/${project}:${tag}"]) {
        withCredentials([usernamePassword(credentialsId: credentialsId, usernameVariable: 'DOCKER_USER', passwordVariable: 'DOCKER_PASS')]) {
            sh 'set +x; printf "%s" "$DOCKER_PASS" | docker login -u "$DOCKER_USER" --password-stdin'
        }
        sh 'docker push "$IMAGE_NAME"'
    }
}
