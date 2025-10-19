package org.psy.psy.data

import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.storage.storage
import org.psy.psy.util.SharedImage
import org.psy.psy.util.getPath

class StorageService {
    private val storage = Firebase.storage

    suspend fun uploadImage(image: SharedImage): String {
        val imagePath = getPath(image)
        val ref = storage.reference.child("images/${imagePath?.substringAfterLast("/")}")
        ref.putFile(imagePath!!)
        return ref.getDownloadUrl()
    }
}