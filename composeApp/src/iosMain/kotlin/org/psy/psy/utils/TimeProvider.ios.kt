package org.psy.psy.utils

import platform.Foundation.NSDate
import platform.Foundation.timeIntervalSince1970

/**
 * iOS implementation of TimeProvider
 * Uses NSDate.timeIntervalSince1970 to get current timestamp
 */
actual object TimeProvider {
    actual fun currentTimeMillis(): Long {
        return (NSDate().timeIntervalSince1970 * 1000).toLong()
    }
}