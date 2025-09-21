package org.psy.psy.utils

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ProvidedValue
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import java.util.Locale

actual object LocalAppLocale {
    private var defaultLocale: Locale? = null
    
    actual val current: String
        @Composable get() = customAppLocale ?: Locale.getDefault().language

    @Composable
    actual infix fun provides(value: String?): ProvidedValue<*> {
        val configuration = LocalConfiguration.current
        val context = LocalContext.current

        if (defaultLocale == null) {
            defaultLocale = Locale.getDefault()
        }

        val newLocale = when(value) {
            null -> defaultLocale!!
            else -> Locale(value)
        }
        
        // Set system-wide locale
        Locale.setDefault(newLocale)
        
        // Update configuration
        val newConfig = android.content.res.Configuration(configuration)
        newConfig.setLocale(newLocale)
        
        // Update resources
        val resources = context.resources
        resources.updateConfiguration(newConfig, resources.displayMetrics)
        
        return LocalConfiguration provides newConfig
    }
}

@Composable
actual fun AppEnvironment(content: @Composable () -> Unit) {
    val currentLanguage by LanguageManager.currentLanguage.collectAsState()
    
    // Update locale when language changes
    if (customAppLocale != currentLanguage.code) {
        customAppLocale = currentLanguage.code
    }
    
    CompositionLocalProvider(
        LocalAppLocale provides customAppLocale,
    ) {
        key(customAppLocale) {
            content()
        }
    }
}
