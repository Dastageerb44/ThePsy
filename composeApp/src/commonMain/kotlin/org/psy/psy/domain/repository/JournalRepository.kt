package org.psy.psy.domain.repository

import org.psy.psy.domain.model.Journal

interface JournalRepository {
    suspend fun addJournal(journal: Journal): Result<Unit>
    suspend fun getJournals(pageSize: Int, lastVisibleJournalId: String? = null): Result<List<Journal>>
    suspend fun updateJournal(journal: Journal): Result<Unit>
    suspend fun deleteJournal(journalId: String): Result<Unit>
}