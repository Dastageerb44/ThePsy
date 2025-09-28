package org.psy.psy.data.firebase

import kotlinx.coroutines.suspendCancellableCoroutine
import org.psy.psy.domain.model.User
import org.psy.psy.data.models.UserRole
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

// JS interop declarations
@JsModule("firebase/app")
@JsModule("firebase/auth")
external object FirebaseWeb {
    fun initializeApp(config: dynamic): dynamic
    fun getAuth(app: dynamic = definedExternally): dynamic
}

@JsModule("firebase/firestore")
external object FirebaseFirestoreWeb {
    fun getFirestore(app: dynamic = definedExternally): dynamic
}

external class Auth {
    fun createUserWithEmailAndPassword(email: String, password: String): Promise<dynamic>
    fun signInWithEmailAndPassword(email: String, password: String): Promise<dynamic>
    fun signOut(): Promise<dynamic>
    fun sendEmailVerification(): Promise<dynamic>
    val currentUser: dynamic?
}

external class User {
    val uid: String
    val email: String?
    val displayName: String?
    val phoneNumber: String?
    val emailVerified: Boolean
    fun getIdToken(forceRefresh: Boolean = definedExternally): Promise<String>
    fun sendEmailVerification(): Promise<dynamic>
}

external class UserCredential {
    val user: User?
}

/**
 * Web (WASM) implementation of Firebase Auth using Firebase Web SDK with JS interop
 */
actual class FirebaseAuth {
    private val auth: Auth
    private val app: dynamic
    
    init {
        // Firebase configuration
        val firebaseConfig = js("""
        {
            apiKey: "AIzaSyD3toBnuEyr1DRu45MXH1v8uGhE9Eoth8Q",
            authDomain: "app-template-4-9-0-dasta-b92e8.firebaseapp.com",
            projectId: "app-template-4-9-0-dasta-b92e8",
            storageBucket: "app-template-4-9-0-dasta-b92e8.firebasestorage.app",
            messagingSenderId: "249536162989",
            appId: "1:249536162989:web:4edda1073e6140eed76a24"
        }
        """)
        
        this.app = FirebaseWeb.initializeApp(firebaseConfig)
        this.auth = FirebaseWeb.getAuth(this.app)
    }
    
    actual suspend fun signUp(email: String, password: String): AuthResult {
        return suspendCancellableCoroutine { continuation ->
            try {
                auth.createUserWithEmailAndPassword(email, password)
                    .then { result: UserCredential ->
                        val firebaseUser = result.user
                        if (firebaseUser != null) {
                            val user = User(
                                uid = firebaseUser.uid,
                                email = firebaseUser.email ?: email,
                                displayName = firebaseUser.displayName ?: "",
                                role = UserRole.PATIENT,
                                phoneNumber = firebaseUser.phoneNumber,
                                isEmailVerified = firebaseUser.emailVerified
                            )
                            
                            continuation.resume(AuthResult(
                                user = user,
                                idToken = null, // Will be fetched separately
                                refreshToken = null,
                                isSuccess = true
                            ))
                        } else {
                            continuation.resume(AuthResult(
                                user = null,
                                idToken = null,
                                refreshToken = null,
                                isSuccess = false,
                                errorMessage = "Failed to create user"
                            ))
                        }
                    }
                    .catch { error: dynamic ->
                        continuation.resume(AuthResult(
                            user = null,
                            idToken = null,
                            refreshToken = null,
                            isSuccess = false,
                            errorMessage = error.message as? String
                        ))
                    }
            } catch (e: Exception) {
                continuation.resumeWithException(e)
            }
        }
    }
    
    actual suspend fun signIn(email: String, password: String): AuthResult {
        return suspendCancellableCoroutine { continuation ->
            try {
                auth.signInWithEmailAndPassword(email, password)
                    .then { result: UserCredential ->
                        val firebaseUser = result.user
                        if (firebaseUser != null) {
                            val user = User(
                                uid = firebaseUser.uid,
                                email = firebaseUser.email ?: email,
                                displayName = firebaseUser.displayName ?: "",
                                role = UserRole.PATIENT, // Should be loaded from Firestore
                                phoneNumber = firebaseUser.phoneNumber,
                                isEmailVerified = firebaseUser.emailVerified
                            )
                            
                            continuation.resume(AuthResult(
                                user = user,
                                idToken = null, // Will be fetched separately
                                refreshToken = null,
                                isSuccess = true
                            ))
                        } else {
                            continuation.resume(AuthResult(
                                user = null,
                                idToken = null,
                                refreshToken = null,
                                isSuccess = false,
                                errorMessage = "Failed to sign in"
                            ))
                        }
                    }
                    .catch { error: dynamic ->
                        continuation.resume(AuthResult(
                            user = null,
                            idToken = null,
                            refreshToken = null,
                            isSuccess = false,
                            errorMessage = error.message as? String
                        ))
                    }
            } catch (e: Exception) {
                continuation.resumeWithException(e)
            }
        }
    }
    
    actual suspend fun signOut(): Boolean {
        return suspendCancellableCoroutine { continuation ->
            try {
                auth.signOut()
                    .then {
                        continuation.resume(true)
                    }
                    .catch { error: dynamic ->
                        continuation.resume(false)
                    }
            } catch (e: Exception) {
                continuation.resume(false)
            }
        }
    }
    
    actual suspend fun sendEmailVerification(): Boolean {
        return suspendCancellableCoroutine { continuation ->
            try {
                val currentUser = auth.currentUser
                if (currentUser != null) {
                    currentUser.sendEmailVerification()
                        .then {
                            continuation.resume(true)
                        }
                        .catch { error: dynamic ->
                            continuation.resume(false)
                        }
                } else {
                    continuation.resume(false)
                }
            } catch (e: Exception) {
                continuation.resume(false)
            }
        }
    }
    
    actual fun getCurrentUser(): User? {
        val firebaseUser = auth.currentUser
        return firebaseUser?.let { user ->
            User(
                uid = user.uid,
                email = user.email ?: "",
                displayName = user.displayName ?: "",
                role = UserRole.PATIENT, // Should be loaded from Firestore
                phoneNumber = user.phoneNumber,
                isEmailVerified = user.emailVerified
            )
        }
    }
    
    actual fun getCurrentIdToken(): String? {
        val currentUser = auth.currentUser
        return if (currentUser != null) {
            // This is synchronous in the actual implementation
            // For now, return null and implement async version if needed
            null
        } else {
            null
        }
    }
}
