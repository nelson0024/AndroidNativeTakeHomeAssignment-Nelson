package com.crypto.exchange.androidnativetakehomeassignment.domain.usecase

import com.crypto.exchange.androidnativetakehomeassignment.data.entity.HobbyEntity
import com.crypto.exchange.androidnativetakehomeassignment.data.repository.HobbiesRepository
import kotlinx.coroutines.flow.Flow
import org.koin.core.annotation.Factory

@Factory
class GetAllHobbiesUseCase(
    private val hobbiesRepository: HobbiesRepository
) {
    operator fun invoke(): Flow<List<HobbyEntity>> {
        return hobbiesRepository.getAllHobbies()
    }
}