package org.psy.psy.di

import com.russhwolf.settings.NSUserDefaultsSettings
import com.russhwolf.settings.Settings
import org.koin.dsl.module
import org.psy.psy.data.StorageService
import platform.Foundation.NSUserDefaults

actual val platformModule = module {
    single<Settings> { NSUserDefaultsSettings(NSUserDefaults.standardUserDefaults) }
    single { StorageService() }
}
