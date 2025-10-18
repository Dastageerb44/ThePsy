package org.psy.psy.domain.model

import kotlinx.serialization.Serializable

import dev.gitlive.firebase.firestore.Timestamp

@Serializable
data class Notification(
    val id: String = "",
    val type: NotificationType = NotificationType.GENERIC,
    val message: String = "",
    val timeAgo: Timestamp = Timestamp.now(),
    val targetUserIds: List<String> = emptyList(), // e.g. ["userA", "userB"]
    val targetRoles: List<String> = emptyList(),   // e.g. ["therapist", "patient"]
    val global: Boolean = false                    // for everyone
)

@Serializable
enum class NotificationType {
    ASSIGNED, WELLNESS_TIP, GENERIC, DOCTOR
}