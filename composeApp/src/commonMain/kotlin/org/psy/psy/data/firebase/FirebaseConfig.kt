package org.psy.psy.data.firebase

/**
 * Firebase configuration for Ktor-based integration
 * Using REST API endpoints instead of native SDK
 */
object FirebaseConfig {
    const val API_KEY = "AIzaSyD3toBnuEyr1DRu45MXH1v8uGhE9Eoth8Q"
    const val AUTH_DOMAIN = "app-template-4-9-0-dasta-b92e8.firebaseapp.com"
    const val PROJECT_ID = "app-template-4-9-0-dasta-b92e8"
    const val STORAGE_BUCKET = "app-template-4-9-0-dasta-b92e8.firebasestorage.app"
    const val MESSAGING_SENDER_ID = "249536162989"
    const val APP_ID = "1:249536162989:web:4edda1073e6140eed76a24"
    
    // Firebase REST API endpoints
    const val AUTH_BASE_URL = "https://identitytoolkit.googleapis.com/v1"
    const val FIRESTORE_BASE_URL = "https://firestore.googleapis.com/v1/projects/$PROJECT_ID/databases/(default)/documents"
    
    // Firebase Auth REST API endpoints
    const val SIGN_UP_URL = "$AUTH_BASE_URL/accounts:signUp?key=$API_KEY"
    const val SIGN_IN_URL = "$AUTH_BASE_URL/accounts:signInWithPassword?key=$API_KEY"
    const val REFRESH_TOKEN_URL = "$AUTH_BASE_URL/token?key=$API_KEY"
    const val SEND_EMAIL_VERIFICATION_URL = "$AUTH_BASE_URL/accounts:sendOobCode?key=$API_KEY"
}