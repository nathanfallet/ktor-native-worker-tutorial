package me.nathanfallet.ktornativeworkertutorial.messaging.handlers

import me.nathanfallet.ktornativeworkertutorial.Serialization
import me.nathanfallet.ktornativeworkertutorial.messaging.MessageHandler
import me.nathanfallet.ktornativeworkertutorial.services.NotificationService

class SendNotificationHandler(
    private val notificationService: NotificationService,
) : MessageHandler {
    override suspend fun invoke(routingKey: String, body: String) {
        val event = Serialization.json.decodeFromString<SendNotificationEvent>(body)
        notificationService.sendNotification(
            token = event.token,
            title = event.title,
            body = event.body,
        )
    }
}
