def call() {
    dir('backend') {
        bat 'mvn clean package -DskipTests'
    }
}
