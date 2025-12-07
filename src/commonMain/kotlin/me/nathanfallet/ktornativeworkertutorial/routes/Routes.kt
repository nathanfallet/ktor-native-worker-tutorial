package me.nathanfallet.ktornativeworkertutorial.routes

import io.ktor.http.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import me.nathanfallet.ktornativeworkertutorial.Constants
import me.nathanfallet.ktornativeworkertutorial.Serialization
import me.nathanfallet.ktornativeworkertutorial.messaging.MessageBroker
import me.nathanfallet.ktornativeworkertutorial.messaging.handlers.SendNotificationEvent

data class RoutesDependencies(
    val messageBroker: MessageBroker,
)

fun Route.registerRoutes(dependencies: RoutesDependencies) = with(dependencies) {
    post<NotificationPayload>("/api/notifications") { payload ->
        val event = SendNotificationEvent(
            title = payload.title,
            body = payload.body,
            token = payload.token,
        )
        messageBroker.publish(
            Constants.RABBITMQ_EXCHANGE, Constants.RABBITMQ_ROUTING_KEY,
            Serialization.json.encodeToString(event),
        )
        call.respond(HttpStatusCode.OK)
    }
}
