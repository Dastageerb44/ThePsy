package org.psy.psy.utils

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ProvidedValue
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import org.jetbrains.compose.resources.configureWebResources

actual object LocalAppLocale {
    actual val current: String
        @Composable get() = customAppLocale ?: "en"
    
    @Composable
    actual infix fun provides(value: String?): ProvidedValue<*> {
        // Configure web resources immediately, not in LaunchedEffect
        configureWebResources {
            resourcePathMapping { path ->
                when {
                    path.contains("Res/values") -> {
                        val locale = value ?: "en"
                        path.replace("Res/values", "Res/values-$locale")
                    }
                    else -> path
                }
            }
        }
        return androidx.compose.runtime.compositionLocalOf { value } provides value
    }
}

@Composable
actual fun AppEnvironment(content: @Composable () -> Unit) {
    val currentLanguage by LanguageManager.currentLanguage.collectAsState()
    
    // Update locale immediately, not in LaunchedEffect
    customAppLocale = currentLanguage.code
    
    CompositionLocalProvider(
        LocalAppLocale provides customAppLocale
    ) {
        key(customAppLocale) {
            content()
        }
    }
}