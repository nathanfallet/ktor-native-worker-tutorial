package me.nathanfallet.ktornativeworkertutorial.messaging.handlers

import kotlinx.serialization.Serializable

@Serializable
data class SendNotificationEvent(
    val title: String,
    val body: String,
    val token: String,
)
