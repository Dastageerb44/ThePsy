package org.psy.psy.di

import dev.gitlive.firebase.Firebase
import io.ktor.client.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.plugins.logging.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json
import org.koin.dsl.module
import org.psy.psy.data.local.LocalStorageService
import org.psy.psy.data.firebase.FirebaseService
import org.psy.psy.data.firebase.ChatService
import org.psy.psy.domain.usecase.chat.GetUserProfileUseCase
import org.psy.psy.data.repository.AuthRepositoryFirebase
import org.psy.psy.data.repository.ChatRepositoryFirebase
import org.psy.psy.data.repository.MoodTrackerRepositoryImpl
import org.psy.psy.domain.repository.AuthRepository
import org.psy.psy.domain.repository.MoodTrackerRepository
import org.psy.psy.domain.repository.ChatRepository
import org.psy.psy.domain.usecase.auth.GetCurrentUserUseCase
import org.psy.psy.domain.usecase.auth.LogoutUseCase
import org.psy.psy.domain.usecase.auth.SignInUseCase
import org.psy.psy.domain.usecase.auth.SignUpUseCase
import org.psy.psy.domain.usecase.auth.UpdateUserQuestionnaireAnswersUseCase
import org.psy.psy.domain.usecase.auth.SendEmailVerificationUseCase
import org.psy.psy.domain.usecase.auth.VerifyEmailStatusUseCase
import org.psy.psy.domain.usecase.auth.MatchTherapistUseCase
import org.psy.psy.presentation.screens.auth.AuthViewModel
import org.psy.psy.presentation.screens.patient.mood_tracker.MoodTrackerViewModel
import org.psy.psy.presentation.screens.chat.ChatViewModel
import org.psy.psy.data.repository.JournalRepositoryImpl
import org.psy.psy.domain.repository.JournalRepository
import org.psy.psy.presentation.screens.patient.journal.JournalTrackerViewModel
import org.psy.psy.presentation.therapist.complete_profile_form.TherapistApplicationViewModel
import org.psy.psy.data.repository.phq.PHQRepositoryImpl
import org.psy.psy.domain.repository.phq.PHQRepository
import org.psy.psy.data.repository.TherapistProfileRepositoryImpl
import org.psy.psy.domain.repository.TherapistProfileRepository
import org.psy.psy.data.repository.NotificationRepositoryImpl
import org.psy.psy.domain.repository.NotificationRepository
import org.psy.psy.presentation.screens.notification.NotificationViewModel
import org.psy.psy.presentation.screens.patient.home.PatientHomeViewModel
import org.psy.psy.presentation.screens.patient.phq.PHQViewModel
import kotlin.math.sin

import org.psy.psy.data.repository.SelfCareRepositoryImpl
import org.psy.psy.domain.repository.SelfCareRepository
import org.psy.psy.presentation.patient.selfcare_evaluation.SelfCareViewModel
import org.psy.psy.data.StorageService
import org.psy.psy.data.repository.StorageRepositoryImpl
import org.psy.psy.domain.repository.StorageRepository

val appModule = module {
    
    // Firebase Services

    single<ChatService> { ChatService() }

    single<FirebaseService> { FirebaseService(get()) }

    single<StorageService> { StorageService() }

    // Local Storage (Settings is provided by platform modules)
    single<LocalStorageService> { LocalStorageService(get()) }
    
    // HTTP Client
    single<HttpClient> {
        HttpClient {
            install(ContentNegotiation) {
                json(Json {
                    ignoreUnknownKeys = true
                    isLenient = true
                    encodeDefaults = false
                })
            }
            install(Logging) {
                logger = object : Logger {
                    override fun log(message: String) {
                        println("🌐 HTTP: $message")
                    }
                }
                level = LogLevel.ALL
                filter { request ->
                    request.url.host.contains("googleapis.com") || 
                    request.url.host.contains("firestore.googleapis.com") ||
                    request.url.host.contains("identitytoolkit.googleapis.com")
                }
                sanitizeHeader { header -> header == "Authorization" }
            }
        }
    }
    
    // Data Layer
    single<AuthRepository> { AuthRepositoryFirebase(get(), get()) }
    single<ChatRepository> { ChatRepositoryFirebase(get()) }
    single<MoodTrackerRepository> { MoodTrackerRepositoryImpl(get()) }
    single<StorageRepository> { StorageRepositoryImpl(get()) }

    single<JournalRepository> { JournalRepositoryImpl(get()) }
    single<PHQRepository> { PHQRepositoryImpl(get()) }

    single<TherapistProfileRepository> { TherapistProfileRepositoryImpl(get()) }
    single<NotificationRepository> { NotificationRepositoryImpl(get()) }
    single<SelfCareRepository> { SelfCareRepositoryImpl(get()) }
    single<NotificationViewModel> { NotificationViewModel(get()) }
    single<SelfCareViewModel> { SelfCareViewModel(get()) }
    
    // Domain Layer - Use Cases
    single<SignUpUseCase> { SignUpUseCase(get()) }
    single<SignInUseCase> { SignInUseCase(get()) }
    single<GetCurrentUserUseCase> { GetCurrentUserUseCase(get()) }
    single<LogoutUseCase> { LogoutUseCase(get()) }
    single<UpdateUserQuestionnaireAnswersUseCase> { UpdateUserQuestionnaireAnswersUseCase(get()) }
    single<SendEmailVerificationUseCase> { SendEmailVerificationUseCase(get()) }
    single<VerifyEmailStatusUseCase> { VerifyEmailStatusUseCase(get()) }
    single<MatchTherapistUseCase> { MatchTherapistUseCase(get(), get(), get()) }
    single<GetUserProfileUseCase> { GetUserProfileUseCase(get()) }
    
    // Presentation Layer
    single<AuthViewModel> { AuthViewModel(get(), get(), get(), get(), get(), get(), get()) }
    single<ChatViewModel> { ChatViewModel(get(), get(), get(), get()) }
    single<MoodTrackerViewModel> { MoodTrackerViewModel(get(), get()) }
    single<JournalTrackerViewModel> { JournalTrackerViewModel(get()) }

    single<PHQViewModel> { PHQViewModel(get()) }
    single<PatientHomeViewModel> { PatientHomeViewModel(get()) }
    single<TherapistApplicationViewModel> { TherapistApplicationViewModel(get(), get(), get()) }

}
