package org.psy.psy.utils

/**
 * Platform-specific time provider interface
 * Provides current timestamp in milliseconds since epoch
 */
expect object TimeProvider {
    /**
     * Returns the current time in milliseconds since epoch (January 1, 1970, 00:00:00 GMT)
     */
    fun currentTimeMillis(): Long
}