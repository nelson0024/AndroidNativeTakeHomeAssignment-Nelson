package com.crypto.exchange.androidnativetakehomeassignment.viewmodel

import androidx.compose.runtime.Immutable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.crypto.exchange.androidnativetakehomeassignment.R
import com.crypto.exchange.androidnativetakehomeassignment.core.model.StringResource
import com.crypto.exchange.androidnativetakehomeassignment.data.entity.HobbyEntity
import com.crypto.exchange.androidnativetakehomeassignment.domain.usecase.GetAllHobbiesUseCase
import com.crypto.exchange.androidnativetakehomeassignment.domain.usecase.FetchHobbiesUseCase
import com.crypto.exchange.androidnativetakehomeassignment.domain.usecase.GetSelectedHobbyNamesUseCase
import com.crypto.exchange.androidnativetakehomeassignment.domain.usecase.SaveSelectedHobbiesUseCase
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import org.koin.android.annotation.KoinViewModel

@KoinViewModel
class SelectHobbiesViewModel(
    private val getAllHobbiesUseCase: GetAllHobbiesUseCase,
    private val getSelectedHobbyNamesUseCase: GetSelectedHobbyNamesUseCase,
    private val saveSelectedHobbiesUseCase: SaveSelectedHobbiesUseCase,
    private val fetchHobbiesUseCase: FetchHobbiesUseCase,
) : ViewModel() {
    private val searchQuery = MutableStateFlow("")
    private val internalSelected = MutableStateFlow<Set<String>>(emptySet())
    private val isInitialLoading = MutableStateFlow(true)
    private var lastEffectiveSelected: Set<String> = emptySet()

    val uiState: StateFlow<SelectHobbiesUiState> = combine(
        getAllHobbiesUseCase(),
        getSelectedHobbyNamesUseCase(),
        searchQuery,
        internalSelected,
        isInitialLoading,
    ) { allHobbies, persistedSelected, query, internalSel, loading ->
        if (loading) {
            SelectHobbiesUiState.Loading
        } else {
            val effectiveSelected = internalSel.ifEmpty { persistedSelected.toSet() }
            lastEffectiveSelected = effectiveSelected
            val uiModels = allHobbies.map { it.toUiModel() }
            SelectHobbiesUiState.Success(
                hobbies = uiModels.toImmutableList(),
                selectedNames = effectiveSelected,
                searchQuery = query,
            )
        }
    }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = SelectHobbiesUiState.Loading
        )

    init {
        viewModelScope.launch {
            isInitialLoading.value = false
            do {
                fetchHobbiesUseCase()
                delay(3000)
            } while (isActive)
        }
    }

    fun updateSearchQuery(query: String) {
        searchQuery.value = query
    }

    fun toggleSelection(name: String) {
        val newSet = lastEffectiveSelected.toMutableSet().also { set ->
            if (!set.add(name)) set.remove(name)
        }
        internalSelected.value = newSet
        viewModelScope.launch {
            saveSelectedHobbiesUseCase(newSet.toList())
        }
    }

    private fun HobbyEntity.toUiModel(): HobbyUiModel {
        return HobbyUiModel(
            name = this.name,
            displayName = StringResource.ResString(this.localisationKey),
            numberOfSelections = StringResource.Res(
                R.string.selected_by_users,
                this.numberOfSelections
            )
        )
    }
}

@Immutable
sealed interface SelectHobbiesUiState {
    data object Loading : SelectHobbiesUiState
    data class Success(
        val hobbies: ImmutableList<HobbyUiModel>,
        val selectedNames: Set<String>,
        val searchQuery: String,
    ) : SelectHobbiesUiState
}