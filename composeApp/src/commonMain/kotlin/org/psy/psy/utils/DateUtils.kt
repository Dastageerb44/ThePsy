package org.psy.psy.utils

import dev.gitlive.firebase.firestore.Timestamp
import kotlinx.datetime.Instant
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class)
fun formatTimestamp(timestamp: Timestamp): Pair<String, String> {
    val instant = Instant.fromEpochSeconds(timestamp.seconds, timestamp.nanoseconds.toLong())
    val localDateTime = instant.toLocalDateTime(TimeZone.currentSystemDefault())
    val dayOfWeek = localDateTime.dayOfWeek.name.take(3)
    val dayOfMonth = localDateTime.dayOfMonth.toString()
    return Pair(dayOfMonth, dayOfWeek)
}
