package org.psy.psy.di

import io.ktor.client.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.plugins.logging.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json
import org.koin.dsl.module
import org.psy.psy.data.remote.FirebaseApiService
import org.psy.psy.data.repository.AuthRepositoryImpl
import org.psy.psy.domain.repository.AuthRepository
import org.psy.psy.domain.usecase.auth.GetCurrentUserUseCase
import org.psy.psy.domain.usecase.auth.SignInUseCase
import org.psy.psy.domain.usecase.auth.SignUpUseCase
import org.psy.psy.presentation.viewmodel.AuthViewModel

val appModule = module {
    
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
                logger = Logger.DEFAULT
                level = LogLevel.ALL
            }
        }
    }
    
    // Data Layer
    single<FirebaseApiService> { FirebaseApiService(get()) }
    single<AuthRepository> { AuthRepositoryImpl(get()) }
    
    // Domain Layer - Use Cases
    single<SignUpUseCase> { SignUpUseCase(get()) }
    single<SignInUseCase> { SignInUseCase(get()) }
    single<GetCurrentUserUseCase> { GetCurrentUserUseCase(get()) }
    
    // Presentation Layer
    single<AuthViewModel> { 
        AuthViewModel(
            signUpUseCase = get(),
            signInUseCase = get(),
            getCurrentUserUseCase = get()
        )
    }
}
