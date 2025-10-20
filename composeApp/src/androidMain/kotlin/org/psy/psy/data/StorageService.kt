package org.psy.psy.data

import android.net.Uri
import com.google.firebase.storage.FirebaseStorage
import kotlinx.coroutines.tasks.await
import java.util.UUID

actual class StorageService {
    private val storage = FirebaseStorage.getInstance()

    actual suspend fun uploadImage(imageUri: String): String {
        val uri = android.net.Uri.parse(imageUri)
        val ref = storage.reference.child("images/${java.util.UUID.randomUUID()}")
        val uploadTask = ref.putFile(uri)
        val snapshot = uploadTask.await()
        return snapshot.storage.downloadUrl.await().toString()
    }

    actual suspend fun uploadAudioFile(audio: ByteArray): String {
        val ref = storage.reference.child("audio/${java.util.UUID.randomUUID()}")
        val uploadTask = ref.putBytes(audio)
        val snapshot = uploadTask.await()
        return snapshot.storage.downloadUrl.await().toString()
    }
}
