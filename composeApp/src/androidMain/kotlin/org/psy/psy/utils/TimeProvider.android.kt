package org.psy.psy.utils

/**
 * Android implementation of TimeProvider
 * Uses System.currentTimeMillis() which is available on Android/JVM
 */
actual object TimeProvider {
    actual fun currentTimeMillis(): Long {
        return System.currentTimeMillis()
    }
}