package org.psy.psy

import androidx.compose.ui.window.ComposeUIViewController
import org.koin.core.context.startKoin
import org.psy.psy.di.appModule

fun MainViewController() =
    ComposeUIViewController {
        startKoin {
            modules(appModule)
        }
        App()
    }
