package org.psy.psy.presentation.screens.patient.journal

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.psy.psy.domain.model.Journal
import org.psy.psy.domain.repository.JournalRepository

data class JournalTrackerUiState(
    val journals: List<Journal> = emptyList(),
    val allJournalsLoaded: Boolean = false,
    val isLoading: Boolean = false,
    val error: String? = null,
    val journalSaved: Boolean = false
)

class JournalTrackerViewModel(
    private val journalRepository: JournalRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(JournalTrackerUiState())
    val uiState = _uiState.asStateFlow()

    private var lastVisibleJournalId: String? = null
    private val pageSize = 6


    fun getJournals() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            journalRepository.getJournals(pageSize).onSuccess { journals ->
                _uiState.update {
                    it.copy(
                        journals = journals,
                        allJournalsLoaded = journals.size < pageSize,
                        isLoading = false
                    )
                }
                lastVisibleJournalId = journals.lastOrNull()?.id
            }.onFailure { error ->
                _uiState.update {
                    it.copy(
                        error = error.message ?: "Failed to get journals",
                        isLoading = false
                    )
                }
            }
        }
    }

    fun loadMoreJournals() {
        viewModelScope.launch {
            if (lastVisibleJournalId == null) return@launch
            journalRepository.getJournals(pageSize, lastVisibleJournalId).onSuccess { newJournals ->
                _uiState.update {
                    it.copy(
                        journals = it.journals + newJournals,
                        allJournalsLoaded = newJournals.size < pageSize
                    )
                }
                lastVisibleJournalId = newJournals.lastOrNull()?.id
            }.onFailure { error ->
                _uiState.update {
                    it.copy(error = error.message ?: "Failed to get journals")
                }
            }
        }
    }

    fun addJournal(title: String, description: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            val journal = Journal(title = title, description = description)
            journalRepository.addJournal(journal).onSuccess {
                getJournals()
                _uiState.update { it.copy(journalSaved = true) }
            }.onFailure { error ->
                _uiState.update {
                    it.copy(error = error.message ?: "Failed to add journal", isLoading = false)
                }
            }
        }
    }

    fun journalSavedHandled() {
        _uiState.update { it.copy(journalSaved = false) }
    }

    fun updateJournal(journal: Journal) {
        viewModelScope.launch {
            journalRepository.updateJournal(journal).onSuccess {
                _uiState.update {
                    val updatedJournals = it.journals.map {
                        if (it.id == journal.id) journal else it
                    }
                    it.copy(journals = updatedJournals)
                }
            }.onFailure { error ->
                _uiState.update {
                    it.copy(error = error.message ?: "Failed to update journal")
                }
            }
        }
    }

    fun deleteJournal(journalId: String) {
        viewModelScope.launch {
            journalRepository.deleteJournal(journalId).onSuccess {
                _uiState.update {
                    it.copy(journals = it.journals.filterNot { it.id == journalId })
                }
            }.onFailure { error ->
                _uiState.update {
                    it.copy(error = error.message ?: "Failed to delete journal")
                }
            }
        }
    }
}
