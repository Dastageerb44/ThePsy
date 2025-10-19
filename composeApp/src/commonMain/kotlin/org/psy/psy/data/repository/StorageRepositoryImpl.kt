package org.psy.psy.data.repository

import org.psy.psy.data.StorageService
import org.psy.psy.domain.repository.StorageRepository
import org.psy.psy.util.SharedImage

class StorageRepositoryImpl(private val storageService: StorageService) : StorageRepository {
    override suspend fun uploadImage(image: SharedImage): String {
        return storageService.uploadImage(image)
    }

    override suspend fun uploadAudioFile(audio: ByteArray): String {
        return storageService.uploadAudio(audio)
    }
}