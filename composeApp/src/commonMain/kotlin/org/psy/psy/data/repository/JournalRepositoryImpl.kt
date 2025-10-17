package org.psy.psy.data.repository

import org.psy.psy.data.firebase.FirebaseService
import org.psy.psy.domain.model.Journal
import org.psy.psy.domain.repository.JournalRepository

class JournalRepositoryImpl(
    private val firebaseService: FirebaseService
) : JournalRepository {

    private val collection = "journals"

    override suspend fun addJournal(journal: Journal): Result<Unit> {
        return try {
            firebaseService.addJournal(journal)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getJournals(pageSize: Int, lastVisibleJournalId: String?): Result<List<Journal>> {
        return try {
            val journals = firebaseService.getJournals(pageSize, lastVisibleJournalId)
            Result.success(journals)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun updateJournal(journal: Journal): Result<Unit> {
        return try {
            firebaseService.updateJournal(journal)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun deleteJournal(journalId: String): Result<Unit> {
        return try {
            firebaseService.deleteJournal(journalId)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}