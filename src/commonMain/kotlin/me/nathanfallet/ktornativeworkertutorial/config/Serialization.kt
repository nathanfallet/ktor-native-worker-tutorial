package me.nathanfallet.ktornativeworkertutorial.config

import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.application.*
import io.ktor.server.plugins.contentnegotiation.*
import me.nathanfallet.ktornativeworkertutorial.Serialization

/**
 * Configures serialization for the Ktor application.
 */
fun Application.configureSerialization() {
    install(ContentNegotiation) {
        json(Serialization.json)
    }
}
