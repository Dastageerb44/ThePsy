package org.psy.psy.utils

import java.io.File

actual fun readFileAsByteArray(path: String): ByteArray {
    return File(path).readBytes()
}
