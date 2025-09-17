package org.psy.psy

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport
import kotlinx.browser.document
import org.koin.core.context.startKoin
import org.psy.psy.di.appModule
import org.psy.psy.di.platformModule

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    startKoin {
        modules(appModule, platformModule)
    }

    ComposeViewport(document.body!!) {
        App()
    }
}
