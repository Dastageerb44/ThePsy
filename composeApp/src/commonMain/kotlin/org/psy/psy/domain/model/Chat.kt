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


data class Conversation(
    val id: String,
    val occupants: List<String>,
    val lastMessage: ChatMessage? = null,
    val createdAt: Timestamp = Timestamp.now()
)
