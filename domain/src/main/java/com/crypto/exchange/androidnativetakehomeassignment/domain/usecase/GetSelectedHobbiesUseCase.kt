package com.crypto.exchange.androidnativetakehomeassignment.domain.usecase

import com.crypto.exchange.androidnativetakehomeassignment.data.entity.HobbyEntity
import com.crypto.exchange.androidnativetakehomeassignment.data.repository.HobbiesRepository
import kotlinx.coroutines.flow.Flow
import org.koin.core.annotation.Factory

@Factory
class GetSelectedHobbiesUseCase(
    private val hobbiesRepository: HobbiesRepository
) {
    /**
     * Get selected hobbies as a reactive Flow
     * @return Flow of list of selected hobbies
     */
    operator fun invoke(): Flow<List<HobbyEntity>> {
        return hobbiesRepository.getSelectedHobbies()
    }
}

