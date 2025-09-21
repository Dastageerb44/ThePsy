package org.psy.psy.data.models

import kotlinx.serialization.Serializable

/**
 * Represents the target audience for therapy sessions
 */
@Serializable
enum class TherapyFor(val displayName: String) {
    INDIVIDUAL("Individual"),
    COUPLE("Couple")
}