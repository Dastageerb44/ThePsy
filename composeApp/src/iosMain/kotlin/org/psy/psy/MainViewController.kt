package org.psy.psy

import androidx.compose.ui.window.ComposeUIViewController
import org.koin.core.context.startKoin
import org.psy.psy.di.appModule
import org.psy.psy.di.platformModule

fun MainViewController() =
    ComposeUIViewController {
        startKoin {
            modules(appModule, platformModule)
        }
        App()
    }
