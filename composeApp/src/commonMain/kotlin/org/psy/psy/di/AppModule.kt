package org.psy.psy.di

import io.ktor.client.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.plugins.logging.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module
import org.psy.psy.repository.ProductRepository
import org.psy.psy.service.ApiService
import org.psy.psy.viewmodel.ProductViewModel

val appModule = module {
    // Configured HttpClient instance
    single {
        HttpClient {
            install(ContentNegotiation) {
                json(Json {
                    prettyPrint = true
                    isLenient = true
                    ignoreUnknownKeys = true
                })
            }
            install(Logging) {
                logger = Logger.DEFAULT
                level = LogLevel.ALL
            }
        }
    }
    
    // Single instance of ApiService that depends on HttpClient
    singleOf(::ApiService)
    
    // Single instance of ProductRepository that depends on ApiService
    singleOf(::ProductRepository)
    
    // ViewModel depends on ProductRepository
    factory { ProductViewModel(get()) }
}