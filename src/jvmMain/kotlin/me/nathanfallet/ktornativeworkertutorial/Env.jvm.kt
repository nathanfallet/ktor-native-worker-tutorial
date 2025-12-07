package me.nathanfallet.ktornativeworkertutorial

actual fun getEnv(name: String): String? {
    return System.getenv(name)
}

actual fun readFile(path: String): String {
    return java.io.File(path).readText()
}
