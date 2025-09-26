package org.psy.psy.utils

/**
 * External JavaScript function to get current timestamp
 */
@JsModule("./dateUtils.js")
external fun getCurrentTimeMillis(): Double

/**
 * Web (WASM-JS) implementation of TimeProvider
 * Uses external JavaScript function to get current timestamp
 */
actual object TimeProvider {
    actual fun currentTimeMillis(): Long {
        return getCurrentTimeMillis().toLong()
    }
}