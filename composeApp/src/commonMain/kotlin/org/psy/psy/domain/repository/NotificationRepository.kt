package org.psy.psy.domain.repository

import org.psy.psy.domain.model.Notification

import org.psy.psy.domain.model.NotificationType

interface NotificationRepository {
    suspend fun getNotifications(): Result<List<Notification>>
    suspend fun addNotification(notification: Notification): Result<Unit>
    suspend fun sendGlobalNotification(message: String): Result<Unit>
    suspend fun sendNotificationToRoles(roles: List<String>, message: String, type: NotificationType): Result<Unit>
    suspend fun sendNotificationToUsers(userIds: List<String>, message: String, type: NotificationType): Result<Unit>
    suspend fun sendNotificationToUser(userId: String, message: String, type: NotificationType): Result<Unit>
}