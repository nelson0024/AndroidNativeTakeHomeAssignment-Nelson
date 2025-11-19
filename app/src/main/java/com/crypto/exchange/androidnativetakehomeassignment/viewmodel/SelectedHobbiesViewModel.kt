package com.crypto.exchange.androidnativetakehomeassignment.viewmodel

import androidx.compose.runtime.Immutable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.crypto.exchange.androidnativetakehomeassignment.core.model.StringResource
import com.crypto.exchange.androidnativetakehomeassignment.data.entity.HobbyEntity
import com.crypto.exchange.androidnativetakehomeassignment.domain.usecase.FetchHobbiesUseCase
import com.crypto.exchange.androidnativetakehomeassignment.domain.usecase.GetAllHobbiesUseCase
import com.crypto.exchange.androidnativetakehomeassignment.domain.usecase.GetSelectedHobbiesUseCase
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import org.koin.android.annotation.KoinViewModel

@KoinViewModel
class SelectedHobbiesViewModel(
    fetchHobbiesUseCase: FetchHobbiesUseCase,
    getSelectedHobbiesUseCase: GetSelectedHobbiesUseCase
) : ViewModel() {
    val uiState: StateFlow<SelectedHobbiesUiState> = getSelectedHobbiesUseCase()
        .onStart {
            fetchHobbiesUseCase()
        }
        .map { hobbies ->
            if (hobbies.isEmpty()) {
                SelectedHobbiesUiState.Empty
            } else {
                val uiModels = hobbies.map { it.toUiModel() }
                SelectedHobbiesUiState.Success(uiModels.toImmutableList())
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = SelectedHobbiesUiState.Loading
        )

    private fun HobbyEntity.toUiModel(): HobbyUiModel {
        return HobbyUiModel(
            name = this.name,
            displayName = StringResource.ResString(this.localisationKey),
            numberOfSelections = StringResource.Text("${this.numberOfSelections}")
        )
    }
}

@Immutable
sealed interface SelectedHobbiesUiState {
    data object Loading : SelectedHobbiesUiState
    data object Empty : SelectedHobbiesUiState
    data class Success(val hobbies: ImmutableList<HobbyUiModel>) : SelectedHobbiesUiState
}

