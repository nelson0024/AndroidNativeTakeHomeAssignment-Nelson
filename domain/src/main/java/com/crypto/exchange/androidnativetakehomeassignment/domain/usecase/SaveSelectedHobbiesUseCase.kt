package com.crypto.exchange.androidnativetakehomeassignment.domain.usecase

import com.crypto.exchange.androidnativetakehomeassignment.data.repository.HobbiesRepository
import org.koin.core.annotation.Factory

@Factory
class SaveSelectedHobbiesUseCase(
    private val hobbiesRepository: HobbiesRepository
) {
    suspend operator fun invoke(hobbyNames: List<String>) {
        hobbiesRepository.saveSelectedHobbyNames(hobbyNames)
    }
}