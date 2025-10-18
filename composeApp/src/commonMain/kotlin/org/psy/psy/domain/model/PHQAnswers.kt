package org.psy.psy.domain.model


import dev.gitlive.firebase.firestore.Timestamp
import kotlinx.serialization.Serializable

@Serializable
data class PHQAnswers(
    val answers: List<Int> = emptyList(),
    val timestamp: Timestamp? = null
)