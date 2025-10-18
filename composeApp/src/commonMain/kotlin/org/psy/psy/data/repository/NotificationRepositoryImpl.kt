package org.psy.psy.data.repository

import dev.gitlive.firebase.firestore.Timestamp
import org.psy.psy.data.firebase.FirebaseService
import org.psy.psy.domain.model.Notification
import org.psy.psy.domain.model.NotificationType
import org.psy.psy.domain.repository.NotificationRepository

class NotificationRepositoryImpl(
    private val firebaseService: FirebaseService
) : NotificationRepository {

    override suspend fun getNotifications(): Result<List<Notification>> {
        return firebaseService.getNotifications()
    }

    override suspend fun addNotification(notification: Notification): Result<Unit> {
        return firebaseService.addNotification(notification)
    }

    override suspend fun sendGlobalNotification(message: String): Result<Unit> {
        val notification = Notification(
            id = firebaseService.generateDocumentId("notifications"),
            message = message,
            type = NotificationType.GENERIC,
            global = true,
            timeAgo = Timestamp.now()
        )
        return addNotification(notification)
    }

    override suspend fun sendNotificationToRoles(roles: List<String>, message: String, type: NotificationType): Result<Unit> {
        val notification = Notification(
            id = firebaseService.generateDocumentId("notifications"),
            message = message,
            type = type,
            targetRoles = roles,
            timeAgo = Timestamp.now()
        )
        return addNotification(notification)
    }

    override suspend fun sendNotificationToUsers(userIds: List<String>, message: String, type: NotificationType): Result<Unit> {
        val notification = Notification(
            id = firebaseService.generateDocumentId("notifications"),
            message = message,
            type = type,
            targetUserIds = userIds,
            timeAgo = Timestamp.now()
        )
        return addNotification(notification)
    }

    override suspend fun sendNotificationToUser(userId: String, message: String, type: NotificationType): Result<Unit> {
        val notification = Notification(
            id = firebaseService.generateDocumentId("notifications"),
            message = message,
            type = type,
            targetUserIds = listOf(userId),
            timeAgo = Timestamp.now()
        )
        return addNotification(notification)
    }
}