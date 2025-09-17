package org.psy.psy.utils

import kotlin.js.Date

/**
 * Web (WASM-JS) implementation of TimeProvider
 * Uses JavaScript Date.now() to get current timestamp
 */
actual object TimeProvider {
    actual fun currentTimeMillis(): Long {
        return Date.now().toLong()
    }
}