package org.psy.psy.domain.model

import dev.gitlive.firebase.firestore.Timestamp
import kotlinx.serialization.Serializable
import org.psy.psy.utils.TimeProvider

/**
 * Domain model for Chat Message
 */
enum class MessageType {
    TEXT,
    IMAGE,
    AUDIO
}

@Serializable
data class ChatMessage(
    val id: String? = null,
    val conversationId: String,
    val message: String = "",
    val timestamp: Timestamp = Timestamp.now(),
    val senderId: String,
    val attachmentUrl: String? = null,
    val messageType: MessageType = MessageType.TEXT,
    val audioDuration: Long? = null
)



@Serializable
data class Conversation(
    val id: String,
    val occupants: List<String>,
    val createdAt: Timestamp = Timestamp.now()
)
