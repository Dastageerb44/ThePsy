package org.psy.psy.data.firebase

import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.firestore.firestore
import dev.gitlive.firebase.firestore.DocumentSnapshot
import dev.gitlive.firebase.firestore.QuerySnapshot
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.onEach
import org.psy.psy.domain.model.ChatMessage
import org.psy.psy.domain.model.Conversation
import org.psy.psy.domain.model.UserProfile
import org.psy.psy.utils.TimeProvider

/**
 * Simplified ChatService for Firestore operations
 * Cache management is handled by ChatViewModel
 */
class ChatService {
    private val firestore = Firebase.firestore

    /**
     * Send a message to a conversation
     */
    suspend fun sendMessage(message: ChatMessage): Boolean {
        return try {
        val messageData = mapOf(
            "id" to message.id,
            "conversationId" to message.conversationId,
            "message" to message.message,
            "timestamp" to message.timestamp,
            "senderId" to message.senderId,
            "senderRole" to message.senderRole.name,
            "isRead" to message.isRead,
            "messageType" to message.messageType.name,
            "attachmentUrl" to message.attachmentUrl
        )

            firestore.collection("conversations")
                .document(message.conversationId)
                .collection("messages")
                .document(message.id)
                .set(messageData)

            // Update conversation's last message and activity
            firestore.collection("conversations")
                .document(message.conversationId)
                .update(
                    mapOf(
                        "lastMessage" to messageData,
                        "lastActivity" to message.timestamp
                    )
                )

            println("🔥 [CHAT] Message sent successfully: ${message.id}")
            true
        } catch (e: Exception) {
            println("🔥 [CHAT ERROR] Failed to send message: ${e.message}")
            false
        }
    }

    /**
     * Listen to messages in a conversation (real-time)
     */
    fun listenToMessages(conversationId: String): Flow<List<ChatMessage>> = callbackFlow {
        firestore.collection("conversations")
            .document(conversationId)
            .collection("messages")
            .orderBy("timestamp")
            .snapshots
            .onEach { snapshot: QuerySnapshot ->
                val messages = snapshot.documents.mapNotNull { document: DocumentSnapshot ->
                    try {
                        val data = document.data<Map<String, Any>>() ?: return@mapNotNull null
                                    ChatMessage(
                                        id = data["id"] as? String ?: document.id,
                                        conversationId = data["conversationId"] as? String ?: conversationId,
                                        message = data["message"] as? String ?: "",
                                        timestamp = data["timestamp"] as? Long ?: TimeProvider.currentTimeMillis(),
                                        senderId = data["senderId"] as? String ?: "",
                                        senderRole = org.psy.psy.data.models.UserRole.valueOf(data["senderRole"] as? String ?: "PATIENT"),
                                        isRead = data["isRead"] as? Boolean ?: false,
                                        messageType = org.psy.psy.domain.model.MessageType.valueOf(data["messageType"] as? String ?: "TEXT"),
                                        attachmentUrl = data["attachmentUrl"] as? String
                                    )
                    } catch (e: Exception) {
                        println("🔥 [CHAT ERROR] Failed to parse message: ${e.message}")
                        null
                    }
                }
                trySend(messages)
            }
            .collect { /* Collect to keep the flow active */ }

        awaitClose {
            // No explicit listener.remove() needed for .snapshots flow, it cancels with the coroutine
        }
    }

    /**
     * Get conversations for a user (therapist or patient)
     * Simplified implementation - returns empty list for now
     * TODO: Implement proper collection query when GitLive Firebase SDK supports it
     */
    suspend fun getConversations(userId: String): List<Conversation> {
        return try {
            // For now, return empty list since collection queries are not fully supported
            // in the current GitLive Firebase SDK version
            println("🔥 [CHAT] Getting conversations for user: $userId (simplified implementation)")
            emptyList()
        } catch (e: Exception) {
            println("🔥 [CHAT ERROR] Failed to get conversations: ${e.message}")
            emptyList()
        }
    }

    /**
     * Create a new conversation between therapist and patient
     */
    suspend fun createConversation(therapistId: String, patientId: String): String? {
        return try {
            // Generate a UUID-like string for document ID
            val chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789"
            val timestamp = TimeProvider.currentTimeMillis().toString()
            val randomPart = (1..8).map { chars.random() }.joinToString("")
            val conversationId = "${timestamp}_${randomPart}"

            // For now, create basic profiles - in production, use GetUserProfileUseCase
            val therapistProfile = UserProfile(
                uid = therapistId,
                displayName = "Therapist",
                email = "therapist@example.com",
                role = org.psy.psy.data.models.UserRole.THERAPIST
            )
            val patientProfile = UserProfile(
                uid = patientId,
                displayName = "Patient",
                email = "patient@example.com",
                role = org.psy.psy.data.models.UserRole.PATIENT
            )

            val conversationData = mapOf(
                "conversationId" to conversationId,
                "therapistId" to therapistId,
                "patientId" to patientId,
                "lastMessage" to null,
                "lastSeen" to TimeProvider.currentTimeMillis(),
                "createdAt" to TimeProvider.currentTimeMillis(),
                "isActive" to true,
                "unreadCount" to 0
            )

            firestore.collection("conversations")
                .document(conversationId)
                .set(conversationData)

            println("🔥 [CHAT] Conversation created successfully: $conversationId")
            conversationId
        } catch (e: Exception) {
            println("🔥 [CHAT ERROR] Failed to create conversation: ${e.message}")
            null
        }
    }

    /**
     * Mark messages as read for a conversation
     */
    suspend fun markMessagesAsRead(conversationId: String, userId: String): Boolean {
        return try {
            // This is a simplified implementation
            // In a real app, you might want to update individual message read status
            firestore.collection("conversations")
                .document(conversationId)
                .update(mapOf("unreadCount" to 0))

            println("🔥 [CHAT] Messages marked as read for conversation: $conversationId")
            true
        } catch (e: Exception) {
            println("🔥 [CHAT ERROR] Failed to mark messages as read: ${e.message}")
            false
        }
    }
}