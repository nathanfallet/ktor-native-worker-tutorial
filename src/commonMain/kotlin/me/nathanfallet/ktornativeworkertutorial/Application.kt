package me.nathanfallet.ktornativeworkertutorial

import io.ktor.server.application.*
import io.ktor.server.cio.*
import io.ktor.server.engine.*
import me.nathanfallet.ktornativeworkertutorial.config.configureKoin
import me.nathanfallet.ktornativeworkertutorial.config.configureRouting
import me.nathanfallet.ktornativeworkertutorial.config.configureSerialization

fun main(args: Array<String>): Unit {
    embeddedServer(CIO, port = 8080, module = Application::module).start(wait = true)
}

fun Application.module() {
    configureKoin()
    configureSerialization()
    configureRouting()
}
