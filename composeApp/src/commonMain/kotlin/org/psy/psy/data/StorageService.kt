package org.psy.psy.data

expect class StorageService {
    suspend fun uploadImage(imageUri: String): String
    suspend fun uploadAudioFile(audio: ByteArray): String
}
