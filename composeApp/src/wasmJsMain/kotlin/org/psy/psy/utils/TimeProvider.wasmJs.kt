package org.psy.psy.utils

import kotlin.time.Clock
import kotlin.time.ExperimentalTime

/**
 * Web (WASM-JS) implementation of TimeProvider
 * Uses JavaScript Date.now() to get current timestamp
 */
actual object TimeProvider {
    @OptIn(ExperimentalTime::class)
    actual fun currentTimeMillis(): Long {
        return (Clock.System.now() as Double).toLong()
    }
}