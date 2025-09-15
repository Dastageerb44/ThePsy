package org.psy.psy

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import org.psy.psy.di.appModule

class PsyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        
        startKoin {
            androidContext(this@PsyApplication)
            modules(appModule)
        }
    }
}