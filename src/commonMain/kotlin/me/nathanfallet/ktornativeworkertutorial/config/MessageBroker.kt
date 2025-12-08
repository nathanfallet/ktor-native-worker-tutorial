package me.nathanfallet.ktornativeworkertutorial.config

import io.ktor.server.application.*
import kotlinx.coroutines.runBlocking
import me.nathanfallet.ktornativeworkertutorial.Constants
import me.nathanfallet.ktornativeworkertutorial.messaging.MessageBroker
import me.nathanfallet.ktornativeworkertutorial.messaging.handlers.SendNotificationHandler
import org.koin.ktor.ext.get
import org.koin.ktor.ext.inject

// TODO: We still have a `runBlocking` here which is not ideal...
fun Application.configureMessageBroker() = runBlocking {
    val messageBroker by inject<MessageBroker>()
    messageBroker.initialize()
    messageBroker.startConsuming(Constants.RABBITMQ_QUEUE, get<SendNotificationHandler>())
}
