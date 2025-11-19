package com.crypto.exchange.androidnativetakehomeassignment.domain.usecase

import com.crypto.exchange.androidnativetakehomeassignment.data.repository.HobbiesRepository
import kotlinx.coroutines.flow.Flow
import org.koin.core.annotation.Factory

@Factory
class GetSelectedHobbyNamesUseCase(
    private val hobbiesRepository: HobbiesRepository
) {
    operator fun invoke(): Flow<List<String>> {
        return hobbiesRepository.getSelectedHobbyNames()
    }
}