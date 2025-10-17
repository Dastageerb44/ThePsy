package org.psy.psy.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class Journal(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val timestamp: Long = 0L,
    val userId: String = ""
)