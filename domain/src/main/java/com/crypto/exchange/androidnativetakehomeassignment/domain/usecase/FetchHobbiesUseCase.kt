package com.crypto.exchange.androidnativetakehomeassignment.domain.usecase

import com.crypto.exchange.androidnativetakehomeassignment.data.entity.HobbyEntity
import com.crypto.exchange.androidnativetakehomeassignment.data.repository.HobbiesRepository
import org.koin.core.annotation.Factory

@Factory
class FetchHobbiesUseCase(
    private val hobbiesRepository: HobbiesRepository
) {
    suspend operator fun invoke(): List<HobbyEntity> {
        return hobbiesRepository.fetchHobbies()
    }
}