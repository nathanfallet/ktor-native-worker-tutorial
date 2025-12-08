package me.nathanfallet.ktornativeworkertutorial.di

import io.ktor.server.application.*
import me.nathanfallet.ktornativeworkertutorial.getEnv
import me.nathanfallet.ktornativeworkertutorial.messaging.MessageBroker
import me.nathanfallet.ktornativeworkertutorial.messaging.RabbitMqMessageBroker
import me.nathanfallet.ktornativeworkertutorial.messaging.handlers.SendNotificationHandler
import me.nathanfallet.ktornativeworkertutorial.routes.RoutesDependencies
import me.nathanfallet.ktornativeworkertutorial.services.NotificationService
import me.nathanfallet.ktornativeworkertutorial.services.NotificationServiceImpl
import org.koin.dsl.module

val Application.mainModule
    get() = module {
        // Services
        single<MessageBroker> {
            RabbitMqMessageBroker(
                coroutineScope = this@mainModule,
                host = getEnv("RABBITMQ_HOST") ?: "localhost",
                port = getEnv("RABBITMQ_PORT")?.toIntOrNull() ?: 5672,
                user = getEnv("RABBITMQ_USER") ?: "guest",
                password = getEnv("RABBITMQ_PASSWORD") ?: "guest",
            )
        }
        single<NotificationService> {
            NotificationServiceImpl(
                serviceAccountPath = getEnv("SERVICE_ACCOUNT_PATH") ?: "firebase-admin-sdk.json",
            )
        }

        // Handlers
        single { SendNotificationHandler(get()) }

        // Routes
        single { RoutesDependencies(get()) }
    }
