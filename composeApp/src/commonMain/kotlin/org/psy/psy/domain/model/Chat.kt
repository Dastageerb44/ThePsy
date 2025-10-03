package org.psy.psy.domain.model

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
    val isRead: Boolean = false,
    val messageType: MessageType = MessageType.TEXT,
    val attachmentUrl: String? = null
)

/**
 * Domain model for Conversation
 */
@Serializable
data class Conversation(
    val conversationId: String,
    val therapistId: String,
    val patientId: String,
    val lastMessage: ChatMessage? = null,
    val lastSeen: Long = TimeProvider.currentTimeMillis(),
    val createdAt: Long = TimeProvider.currentTimeMillis(),
    val isActive: Boolean = true,
    val unreadCount: Int = 0,
    val participants: List<UserProfile> = emptyList()
)

/**
 * Domain model for User Profile (for chat display)
 */
@Serializable
data class UserProfile(
    val uid: String,
    val displayName: String,
    val email: String,
    val profileImageUrl: String? = null,
    val role: org.psy.psy.data.models.UserRole,
    val isOnline: Boolean = false,
    val lastSeen: Long? = null,
    val bio: String? = null
)

/**
 * Message types supported in chat
 */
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

/**
 * Chat state for UI
 */
@Serializable
data class ChatState(
    val conversations: List<Conversation> = emptyList(),
    val currentConversation: Conversation? = null,
    val messages: List<ChatMessage> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val isConnected: Boolean = false
)

/**
 * Result wrapper for chat operations
 */
@Serializable
data class ChatResult<T>(
    val data: T? = null,
    val isSuccess: Boolean,
    val errorMessage: String? = null
)