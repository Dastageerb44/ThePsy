package org.psy.psy.data.remote

import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.client.statement.bodyAsText
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import org.psy.psy.data.firebase.FirebaseConfig
import org.psy.psy.data.remote.dto.*

/**
 * Firebase API service using Ktor HTTP client
 * Implements Firebase REST API for authentication
 */
class FirebaseApiService(
    private val httpClient: HttpClient
) {
    
    suspend fun signUp(email: String, password: String): FirebaseAuthResponse {
        return try {
            val response = httpClient.post(FirebaseConfig.SIGN_UP_URL) {
                contentType(ContentType.Application.Json)
                setBody(FirebaseSignUpRequest(email, password))
            }
            
            if (response.status.isSuccess()) {
                response.body<FirebaseAuthResponse>()
            } else {
                val errorResponse = response.body<FirebaseErrorResponse>()
                throw Exception(errorResponse.error.message)
            }
        } catch (e: Exception) {
            throw Exception("Sign up failed: ${e.message}")
        }
    }
    
    suspend fun signIn(email: String, password: String): FirebaseAuthResponse {
        return try {
            val response = httpClient.post(FirebaseConfig.SIGN_IN_URL) {
                contentType(ContentType.Application.Json)
                setBody(FirebaseSignInRequest(email, password, returnSecureToken = true))
            }
            
            if (response.status.isSuccess()) {
                val authResponse = response.body<FirebaseAuthResponse>()
                println("Sign in response: $authResponse")
                authResponse
            } else {
                val errorResponse = response.body<FirebaseErrorResponse>()
                println("Sign in error: $errorResponse")
                throw Exception(errorResponse.error.message)
            }
        } catch (e: Exception) {
            println("Sign in exception: ${e.message}")
            throw Exception("Sign in failed: ${e.message}")
        }
    }
    
    suspend fun sendEmailVerification(idToken: String): EmailVerificationResponse {
        return try {
            val response = httpClient.post(FirebaseConfig.SEND_EMAIL_VERIFICATION_URL) {
                contentType(ContentType.Application.Json)
                setBody(EmailVerificationRequest(idToken = idToken))
            }
            
            if (response.status.isSuccess()) {
                response.body<EmailVerificationResponse>()
            } else {
                val errorResponse = response.body<FirebaseErrorResponse>()
                throw Exception(errorResponse.error.message)
            }
        } catch (e: Exception) {
            throw Exception("Email verification failed: ${e.message}")
        }
    }
    
    
    suspend fun saveUserToFirestore(uid: String, userData: FirestoreUserDocument): Boolean {
        return try {
            val response = httpClient.patch("${FirebaseConfig.FIRESTORE_BASE_URL}/users/$uid?key=${FirebaseConfig.API_KEY}") {
                contentType(ContentType.Application.Json)
                setBody(userData)
            }
            
            response.status.isSuccess()
        } catch (e: Exception) {
            println("Error saving user to Firestore: ${e.message}")
            false
        }
    }
    
    suspend fun saveUserToFirestoreWithToken(uid: String, userData: FirestoreUserDocument, idToken: String): Boolean {
        return try {
            val url = "${FirebaseConfig.FIRESTORE_BASE_URL}/users/$uid?key=${FirebaseConfig.API_KEY}"
            println("Saving user to Firestore: $url")
            println("Using Firebase ID token: ${idToken.take(20)}...")
            
            val response = httpClient.patch(url) {
                contentType(ContentType.Application.Json)
                header("Authorization", "Bearer $idToken")
                setBody(userData)
            }
            
            println("Save user response status: ${response.status}")
            
            if (response.status.isSuccess()) {
                println("Successfully saved user to Firestore")
                true
            } else {
                val responseBody = response.bodyAsText()
                println("Failed to save user to Firestore: ${response.status}")
                println("Response body: $responseBody")
                false
            }
        } catch (e: Exception) {
            println("Error saving user to Firestore: ${e.message}")
            e.printStackTrace()
            false
        }
    }
    
    suspend fun getUserFromFirestore(uid: String): FirestoreUserDocument? {
        return try {
            val response = httpClient.get("${FirebaseConfig.FIRESTORE_BASE_URL}/users/$uid?key=${FirebaseConfig.API_KEY}")
            
            if (response.status.isSuccess()) {
                response.body<FirestoreUserDocument>()
            } else {
                println("Failed to get user from Firestore: ${response.status}")
                null
            }
        } catch (e: Exception) {
            println("Error getting user from Firestore: ${e.message}")
            null
        }
    }
    
    suspend fun getUserFromFirestoreWithToken(uid: String, idToken: String): FirestoreUserDocument? {
        return try {
            // Use Firebase ID token as query parameter instead of header
            val url = "${FirebaseConfig.FIRESTORE_BASE_URL}/users/$uid?key=${FirebaseConfig.API_KEY}"
            println("Getting user from Firestore: $url")
            println("Using Firebase ID token: ${idToken.take(20)}...")
            
            val response = httpClient.get(url) {
                header("Authorization", "Bearer $idToken")
            }
            
            println("Firestore response status: ${response.status}")
            
            if (response.status.isSuccess()) {
                val userDoc = response.body<FirestoreUserDocument>()
                println("Successfully got user from Firestore: $userDoc")
                userDoc
            } else {
                val responseBody = response.bodyAsText()
                println("Failed to get user from Firestore: ${response.status}")
                println("Response body: $responseBody")
                null
            }
        } catch (e: Exception) {
            println("Error getting user from Firestore: ${e.message}")
            e.printStackTrace()
            null
        }
    }
    
    suspend fun saveDocumentToFirestore(collection: String, documentId: String, data: Map<String, Any>): Boolean {
        return try {
            val firestoreData = data.mapValues { (_, value) ->
                when (value) {
                    is String -> mapOf("stringValue" to value)
                    is Long -> mapOf("integerValue" to value.toString())
                    is Int -> mapOf("integerValue" to value.toString())
                    else -> mapOf("stringValue" to value.toString())
                }
            }

            val response = httpClient.patch("${FirebaseConfig.FIRESTORE_BASE_URL}/$collection/$documentId?key=${FirebaseConfig.API_KEY}") {
                contentType(ContentType.Application.Json)
                setBody(mapOf("fields" to firestoreData))
            }
            
            response.status.isSuccess()
        } catch (e: Exception) {
            println("Error saving document to Firestore: ${e.message}")
            false
        }
    }
    
    suspend fun getCollectionFromFirestore(collection: String, field: String, value: String): List<Map<String, Any>>? {
        return try {
            val response = httpClient.get("${FirebaseConfig.FIRESTORE_BASE_URL}/$collection?key=${FirebaseConfig.API_KEY}") {
                url {
                    parameters.append("where", "$field==$value")
                    parameters.append("orderBy", "timestamp")
                }
            }
            
            if (response.status.isSuccess()) {
                val result = response.body<Map<String, Any>>()
                (result["documents"] as? List<Map<String, Any>>) ?: emptyList()
            } else {
                println("Failed to get collection from Firestore: ${response.status}")
                null
            }
        } catch (e: Exception) {
            println("Error getting collection from Firestore: ${e.message}")
            null
        }
    }
    
    fun close() {
        httpClient.close()
    }
}