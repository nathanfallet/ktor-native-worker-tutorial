package me.nathanfallet.ktornativeworkertutorial.config

import io.ktor.server.application.*
import io.ktor.server.routing.*
import me.nathanfallet.ktornativeworkertutorial.routes.registerRoutes
import org.koin.ktor.ext.get

fun Application.configureRouting() {
    routing {
        registerRoutes(get())
    }
}
