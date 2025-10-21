package org.psy.psy.domain.model

import kotlinx.serialization.Transient
import dev.gitlive.firebase.firestore.Timestamp
import kotlinx.serialization.Serializable

@Serializable
data class Journal(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val userId: String = "",
    val timestamp: Timestamp? = null,
    @Transient var contMenuOpen: Boolean = false
)