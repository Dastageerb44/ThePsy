package org.psy.psy.di

import android.content.Context
import com.russhwolf.settings.Settings
import com.russhwolf.settings.SharedPreferencesSettings
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import org.psy.psy.data.StorageService

actual val platformModule = module {
    single<Settings> { 
        SharedPreferencesSettings(
            androidContext().getSharedPreferences("app_settings", Context.MODE_PRIVATE)
        )
    }
    single { StorageService() }
    
    // AuthRepository is provided by common AppModule using GitLive Firebase KMP SDK
}