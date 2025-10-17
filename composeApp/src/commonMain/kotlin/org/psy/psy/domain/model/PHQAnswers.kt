package org.psy.psy.domain.model


import dev.gitlive.firebase.firestore.Timestamp

data class PHQAnswers(
    val answers: List<Int> = emptyList(),
    val timestamp: Timestamp? = null
)