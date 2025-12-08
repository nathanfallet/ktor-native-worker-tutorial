package me.nathanfallet.ktornativeworkertutorial

import io.ktor.server.application.*
import io.ktor.server.cio.*
import io.ktor.server.engine.*
import me.nathanfallet.ktornativeworkertutorial.config.configureKoin
import me.nathanfallet.ktornativeworkertutorial.config.configureMessageBroker
import me.nathanfallet.ktornativeworkertutorial.config.configureRouting
import me.nathanfallet.ktornativeworkertutorial.config.configureSerialization

fun main() {
    embeddedServer(CIO, port = 8080, module = Application::module).start(wait = true)
}

suspend fun Application.module() {
    configureKoin()
    configureMessageBroker()
    configureSerialization()
    configureRouting()
}
