package me.nathanfallet.ktornativeworkertutorial.services

interface NotificationService {
    suspend fun sendNotification(token: String, title: String, body: String)
}
