package org.psy.psy.utils

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ProvidedValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

// Global variable to track current app locale
var customAppLocale by mutableStateOf<String?>(null)

expect object LocalAppLocale {
    val current: String
        @Composable get
    
    @Composable
    infix fun provides(value: String?): ProvidedValue<*>
}

@Composable
expect fun AppEnvironment(content: @Composable () -> Unit)