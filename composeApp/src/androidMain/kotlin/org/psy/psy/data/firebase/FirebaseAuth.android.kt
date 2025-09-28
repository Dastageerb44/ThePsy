package org.psy.psy.data.firebase

import com.google.firebase.auth.FirebaseAuth as AndroidFirebaseAuth
import com.google.firebase.auth.FirebaseUser as AndroidFirebaseUser
import com.google.firebase.auth.UserProfileChangeRequest
import kotlinx.coroutines.tasks.await
import org.psy.psy.domain.model.User
import org.psy.psy.data.models.UserRole

/**
 * Android implementation of Firebase Auth using Firebase Android SDK
 */
actual class FirebaseAuth {
    private val auth: AndroidFirebaseAuth = AndroidFirebaseAuth.getInstance()
    
    actual suspend fun signUp(email: String, password: String): AuthResult {
        return try {
            val result = auth.createUserWithEmailAndPassword(email, password).await()
            val firebaseUser = result.user
            
            if (firebaseUser != null) {
                val user = User(
                    uid = firebaseUser.uid,
                    email = firebaseUser.email ?: email,
                    displayName = firebaseUser.displayName ?: "",
                    role = UserRole.PATIENT,
                    phoneNumber = firebaseUser.phoneNumber,
                    isEmailVerified = firebaseUser.isEmailVerified
                )
                
                AuthResult(
                    user = user,
                    idToken = getCurrentIdToken(),
                    refreshToken = null, // Firebase Android SDK doesn't expose refresh token directly
                    isSuccess = true
                )
            } else {
                AuthResult(
                    user = null,
                    idToken = null,
                    refreshToken = null,
                    isSuccess = false,
                    errorMessage = "Failed to create user"
                )
            }
        } catch (e: Exception) {
            AuthResult(
                user = null,
                idToken = null,
                refreshToken = null,
                isSuccess = false,
                errorMessage = e.message
            )
        }
    }
    
    actual suspend fun signIn(email: String, password: String): AuthResult {
        return try {
            val result = auth.signInWithEmailAndPassword(email, password).await()
            val firebaseUser = result.user
            
            if (firebaseUser != null) {
                val user = User(
                    uid = firebaseUser.uid,
                    email = firebaseUser.email ?: email,
                    displayName = firebaseUser.displayName ?: "",
                    role = UserRole.PATIENT, // Should be loaded from Firestore
                    phoneNumber = firebaseUser.phoneNumber,
                    isEmailVerified = firebaseUser.isEmailVerified
                )
                
                AuthResult(
                    user = user,
                    idToken = getCurrentIdToken(),
                    refreshToken = null,
                    isSuccess = true
                )
            } else {
                AuthResult(
                    user = null,
                    idToken = null,
                    refreshToken = null,
                    isSuccess = false,
                    errorMessage = "Failed to sign in"
                )
            }
        } catch (e: Exception) {
            AuthResult(
                user = null,
                idToken = null,
                refreshToken = null,
                isSuccess = false,
                errorMessage = e.message
            )
        }
    }
    
    actual suspend fun signOut(): Boolean {
        return try {
            auth.signOut()
            true
        } catch (e: Exception) {
            false
        }
    }
    
    actual suspend fun sendEmailVerification(): Boolean {
        return try {
            val currentUser = auth.currentUser
            if (currentUser != null) {
                currentUser.sendEmailVerification().await()
                true
            } else {
                false
            }
        } catch (e: Exception) {
            false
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
                isEmailVerified = user.isEmailVerified
            )
        }
    }
    
    actual fun getCurrentIdToken(): String? {
        return auth.currentUser?.getIdToken(false)?.result?.token
    }
}
