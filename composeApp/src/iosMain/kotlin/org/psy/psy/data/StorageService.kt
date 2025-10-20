package org.psy.psy.data

actual class StorageService {
    actual suspend fun uploadImage(imageUri: String): String {
        // TODO: Implement for iOS
        println("iOS uploadImage not implemented yet")
        return ""
    }

    actual suspend fun uploadAudioFile(audio: ByteArray): String {
        // TODO: Implement for iOS
        println("iOS uploadAudioFile not implemented yet")
        return ""
    }
}
