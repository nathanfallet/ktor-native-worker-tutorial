package me.nathanfallet.ktornativeworkertutorial.config

import io.ktor.server.application.*
import me.nathanfallet.ktornativeworkertutorial.di.mainModule
import org.koin.ktor.plugin.Koin

fun Application.configureKoin() {
    install(Koin) {
        modules(mainModule)
    }
}
