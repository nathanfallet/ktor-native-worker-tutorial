package me.nathanfallet.ktornativeworkertutorial

expect fun getEnv(name: String): String?

expect fun readFile(path: String): String
