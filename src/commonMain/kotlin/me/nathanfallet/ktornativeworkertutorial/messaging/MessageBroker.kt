package me.nathanfallet.ktornativeworkertutorial.messaging

interface MessageBroker {
    suspend fun publish(exchange: String, routingKey: String, message: String)
    suspend fun startConsuming(queue: String, handler: MessageHandler)
}
