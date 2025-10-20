package org.psy.psy.utils

import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.addressOf
import kotlinx.cinterop.usePinned
import platform.Foundation.NSData
import platform.Foundation.dataWithContentsOfFile
import platform.posix.memcpy

@OptIn(ExperimentalForeignApi::class)
actual fun readFileAsByteArray(path: String): ByteArray {
    val data = NSData.dataWithContentsOfFile(path) ?: return ByteArray(0)
    val bytes = ByteArray(data.length.toInt())
    bytes.usePinned {
        memcpy(it.addressOf(0), data.bytes, data.length)
    }
    return bytes
}
