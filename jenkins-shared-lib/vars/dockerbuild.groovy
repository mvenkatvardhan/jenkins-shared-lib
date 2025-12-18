def call(String imageName) {
    dir('backend') {
        bat "docker build -t ${imageName}:latest ."
    }
}
