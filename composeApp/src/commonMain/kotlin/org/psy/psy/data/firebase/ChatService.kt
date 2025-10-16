package org.psy.psy.data.firebase

import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.auth.auth
import dev.gitlive.firebase.firestore.firestore
import dev.gitlive.firebase.firestore.DocumentSnapshot
import dev.gitlive.firebase.firestore.QuerySnapshot
import dev.gitlive.firebase.firestore.Timestamp
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.onEach
import org.psy.psy.domain.model.ChatMessage
import org.psy.psy.domain.model.Conversation
import org.psy.psy.domain.model.User
import org.psy.psy.utils.TimeProvider

class ChatService() {


    fun auth() = Firebase.auth

    private fun firestore() =  Firebase.firestore

    suspend fun sendMessage(message: ChatMessage): Boolean {
        return try {
            val message = message.copy(id = firestore().collection("conversations").document.id)
            val messageRef = firestore().collection("conversations")
                .document(message.conversationId)
                .collection("messages")
                .document(message.id?:"")

            val conversationRef = firestore().collection("users")
                .document(auth().currentUser?.uid?: "")

            val batch = firestore().batch()

            batch.set(messageRef, message)

            batch.update(
                conversationRef,
                mapOf(
                    "lastMessage" to message,
                )
            )
            
            batch.commit()

            println("🔥 [CHAT] Message sent successfully via batch: ${message.id}")
            true
        } catch (e: Exception) {
            println("🔥 [CHAT ERROR] Failed to send message via batch: ${e.message}")
            e.printStackTrace()
            false
        }
    }

    fun listenToMessages(conversationId: String): Flow<List<ChatMessage>> = callbackFlow {
        firestore().collection("conversations")
            .document(conversationId)
            .collection("messages")
            .orderBy("timestamp", dev.gitlive.firebase.firestore.Direction.ASCENDING)
            .snapshots
            .onEach { snapshot: QuerySnapshot ->
                val messages = snapshot.documents.mapNotNull { document: DocumentSnapshot ->
                    try {
                        val data = document.data<ChatMessage>()
                        data
                    } catch (e: Exception) {
                        println("🔥 [CHAT ERROR] Failed to parse message: ${e.message}")
                        null
                    }
                }
                trySend(messages)
            }
            .collect { }

        awaitClose {
            close()
        }
    }


    suspend fun getConversations(): List<User> {
        return try {

            val snapshot = firestore().collection("users")
                .where { "assignedTherapist" equalTo (auth().currentUser?.uid ?:"") }
                .get()
            println("1234, getConversations: "+snapshot.documents)
            val conversations = snapshot.documents.mapNotNull { document ->
                try {
                    document.data<User>()
                } catch (e: Exception) {
                    e.printStackTrace()
                    null 
                }
            }

            println("1234, getConversations: ${auth().currentUser?.uid} "+conversations)
            conversations

        } catch (e: Exception) {
            println("🔥 [CHAT ERROR] Failed to get conversations: ${e.message}")
            e.printStackTrace()
            emptyList()
        }
    }

    suspend fun createConversation(therapistId: String, patientId: String): String? {
        return try {
            val documentId = firestore().collection("conversations").document.id
            val conversation = Conversation(documentId, listOf(therapistId, patientId))
            firestore().collection("conversations")
                .document(documentId)
                .set(conversation)

            documentId
        } catch (e: Exception) {
            println("🔥 [CHAT ERROR] Failed to create conversation: ${e.message}")
            null
        }
    }
}