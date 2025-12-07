package me.nathanfallet.ktornativeworkertutorial.messaging

interface MessageHandler {
    suspend operator fun invoke(routingKey: String, body: String)
}
