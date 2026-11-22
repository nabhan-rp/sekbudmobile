package com.example.ui

import androidx.lifecycle.ViewModel
import com.example.data.HomeCategoryCard
import com.example.data.SekbudRepository
import com.example.model.InfoPageContent
import com.example.model.InfoPageId
import com.example.model.PublicationItem
import com.example.model.RegistrationAnnouncement
import com.example.model.SectionCategory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class SekbudUiState(
    val directoryCards: List<HomeCategoryCard> = emptyList(),
    val announcement: RegistrationAnnouncement? = null,
    val searchQuery: String = "",
    val selectedSearchFilter: SectionCategory? = null,
    val searchResults: List<PublicationItem> = emptyList()
)

class SekbudViewModel(
    private val repository: SekbudRepository = SekbudRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        SekbudUiState(
            directoryCards = repository.getHomeDirectoryCards(),
            announcement = repository.getRegistrationAnnouncement(),
            searchResults = repository.allPublications
        )
    )
    val uiState: StateFlow<SekbudUiState> = _uiState.asStateFlow()

    fun getPublicationsBySection(section: SectionCategory): List<PublicationItem> =
        repository.getPublicationsBySection(section)

    fun getPublicationById(id: String): PublicationItem? =
        repository.getPublicationById(id)

    fun getInfoPage(pageId: InfoPageId): InfoPageContent =
        repository.getInfoPage(pageId)

    fun updateSearchQuery(query: String) {
        _uiState.update { current ->
            current.copy(
                searchQuery = query,
                searchResults = repository.search(query, current.selectedSearchFilter)
            )
        }
    }

    fun updateSearchFilter(section: SectionCategory?) {
        _uiState.update { current ->
            current.copy(
                selectedSearchFilter = section,
                searchResults = repository.search(current.searchQuery, section)
            )
        }
    }
}
