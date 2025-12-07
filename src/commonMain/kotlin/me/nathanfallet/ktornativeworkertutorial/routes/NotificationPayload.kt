package me.nathanfallet.ktornativeworkertutorial.routes

import kotlinx.serialization.Serializable

@Serializable
data class NotificationPayload(
    val title: String,
    val body: String,
    val token: String,
)
