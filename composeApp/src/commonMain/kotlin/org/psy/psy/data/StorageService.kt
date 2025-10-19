package org.psy.psy.data

import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.storage.storage
import org.psy.psy.util.SharedImage
import org.psy.psy.util.getPath

import kotlin.random.Random

class StorageService {
    private val storage = Firebase.storage

    suspend fun uploadImage(image: SharedImage): String {
        val imagePath = getPath(image)
        val ref = storage.reference.child("images/${imagePath?.substringAfterLast("/")}")
        ref.putFile(imagePath!!)
        return ref.getDownloadUrl()
    }

    suspend fun uploadAudio(audio: ByteArray): String {
        val ref = storage.reference.child("audio/${randomUUID()}")
        ref.putData(audio)
        return ref.getDownloadUrl()
    }

    private fun randomUUID(): String {
        return Random.Default.nextBytes(16).joinToString("") {
            it.toString(16).padStart(2, '0')
        }
    }
}