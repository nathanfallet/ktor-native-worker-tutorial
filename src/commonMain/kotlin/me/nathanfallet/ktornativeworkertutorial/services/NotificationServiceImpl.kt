package me.nathanfallet.ktornativeworkertutorial.services

import digital.guimauve.flareon.core.credentials.GoogleCredentials
import digital.guimauve.flareon.messaging.FcmService
import me.nathanfallet.ktornativeworkertutorial.readFile

class NotificationServiceImpl(
    serviceAccountPath: String,
) : NotificationService {

    private val serviceAccountJson = readFile(serviceAccountPath)
    private val credentials = GoogleCredentials.fromJson(serviceAccountJson)
    private val messaging = FcmService(credentials)

    override suspend fun sendNotification(token: String, title: String, body: String) {
        messaging.sendNotification(token, title, body)
    }

}
