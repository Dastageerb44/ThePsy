package org.psy.psy.domain.model

import dev.gitlive.firebase.firestore.Timestamp
import kotlinx.serialization.Serializable
import org.psy.psy.utils.TimeProvider

/**
 * Domain model for Chat Message
 */
@Serializable
data class ChatMessage(
    val id: String,
    val conversationId: String,
    val message: String,
    val timestamp: Long = TimeProvider.currentTimeMillis(),
    val senderId: String,
    val senderRole: org.psy.psy.data.models.UserRole,
    val messageType: MessageType = MessageType.TEXT,
    val attachmentUrl: String? = null
)


@Serializable
enum class MessageType {
    TEXT,
    IMAGE,
    FILE,
    VOICE,
    VIDEO
}

/**
 * Conversation types
 */
@Serializable
enum class ConversationType {
    DIRECT,
    GROUP
}

/**
 * Domain model for Therapist matching
 * Represents a therapist that has been matched with a patient
 */
@Serializable
data class MatchedTherapist(
    val therapistId: String,
    val displayName: String,
    val email: String,
    val profileImageUrl: String? = null,
    val specialization: String? = null,
    val experience: Int? = null,
    val rating: Float? = null,
    val matchedAt: Long = TimeProvider.currentTimeMillis()
)

data class Conversation(
    val id: String,
    val occupants: List<String>,
    val lastMessage: ChatMessage? = null,
    val createdAt: Timestamp = Timestamp.now()
)
