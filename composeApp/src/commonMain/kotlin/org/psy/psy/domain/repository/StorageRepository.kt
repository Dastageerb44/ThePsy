package org.psy.psy.domain.repository

import org.psy.psy.util.SharedImage

interface StorageRepository {
    suspend fun uploadImage(image: SharedImage): String
    suspend fun uploadAudioFile(audio: ByteArray): String
}