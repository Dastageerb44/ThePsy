package org.psy.psy.domain.usecase.auth

import org.psy.psy.domain.repository.AuthRepository

/**
 * Use case for sending email verification
 */
class SendEmailVerificationUseCase(private val authRepository: AuthRepository) {
    
    suspend operator fun invoke(): Boolean {
        return try {
            val success = authRepository.sendEmailVerification()
            if (success) {
                println("✅ Email verification sent successfully")
            } else {
                println("❌ Failed to send email verification")
            }
            success
        } catch (e: Exception) {
            println("❌ Error sending email verification: ${e.message}")
            false
        }
    }
}
