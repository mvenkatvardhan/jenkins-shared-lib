def call() {
    dir('frontend') {
        bat 'npm install'
        bat 'npm run build'
    }
}
