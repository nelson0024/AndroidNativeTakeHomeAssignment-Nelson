package com.crypto.exchange.androidnativetakehomeassignment.data.repository

import android.util.Log
import com.crypto.exchange.androidnativetakehomeassignment.data.api.response.HobbyResponse
import com.crypto.exchange.androidnativetakehomeassignment.data.datastore.HobbiesDataStore
import com.crypto.exchange.androidnativetakehomeassignment.data.entity.HobbyEntity
import kotlinx.collections.immutable.PersistentList
import kotlinx.collections.immutable.persistentListOf
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import org.koin.core.annotation.Single
import kotlin.random.Random

@Single
class HobbiesRepository(
    private val hobbiesDataStore: HobbiesDataStore
) {
    // Memory cache for hobby entities - indexed by name for quick lookup
    private val hobbyCacheFlow = MutableStateFlow<Map<String, HobbyEntity>>(emptyMap())

    suspend fun fetchHobbies(): List<HobbyEntity> {
        // Simulate API call with 2 seconds delay
        delay(2000)
        
        // Get mock data with random selections
        val responses = getMockHobbyResponses()
        
        // Convert responses to entities and populate cache
        val entities = responses.map { response -> response.toEntity() }
        
        // Update cache flow
        hobbyCacheFlow.update { currentCache ->
            currentCache + entities.associateBy { it.name }
        }
        
        return entities
    }
    
    /**
     * Get selected hobbies as a reactive Flow
     * Maps hobby names from DataStore to full HobbyEntity objects from cache
     */
    fun getSelectedHobbies(): Flow<List<HobbyEntity>> {
        return combine(
            hobbiesDataStore.getSelectedHobbyNames(),
            hobbyCacheFlow
        ) { hobbyNames, cache ->
            hobbyNames.mapNotNull { name -> cache[name] }
        }
    }
    
    /**
     * Expose all hobbies as a reactive Flow from the in-memory cache
     */
    fun getAllHobbies(): Flow<List<HobbyEntity>> {
        return hobbyCacheFlow.map { cache ->
            cache.values.toList()
        }
    }

    /**
     * Persist selected hobby names to local storage
     */
    suspend fun saveSelectedHobbyNames(hobbyNames: List<String>) {
        hobbiesDataStore.saveSelectedHobbyNames(hobbyNames)
    }
    
    /**
     * Get selected hobby names as Flow
     */
    fun getSelectedHobbyNames(): Flow<List<String>> {
        return hobbiesDataStore.getSelectedHobbyNames()
    }
    
    private fun getMockHobbyResponses(): PersistentList<HobbyResponse> {
        return persistentListOf(
            HobbyResponse(
                name = "Listening to Music",
                localisationKey = "hobby_listening_to_music",
                numberOfSelections = 78000 + Random.nextInt(1, 1001)
            ),
            HobbyResponse(
                name = "Watching Movies",
                localisationKey = "hobby_watching_movies",
                numberOfSelections = 72000 + Random.nextInt(1, 1001)
            ),
            HobbyResponse(
                name = "Cooking",
                localisationKey = "hobby_cooking",
                numberOfSelections = 58000 + Random.nextInt(1, 1001)
            ),
            HobbyResponse(
                name = "Reading",
                localisationKey = "hobby_reading",
                numberOfSelections = 52000 + Random.nextInt(1, 1001)
            ),
            HobbyResponse(
                name = "Traveling",
                localisationKey = "hobby_traveling",
                numberOfSelections = 51000 + Random.nextInt(1, 1001)
            ),
            HobbyResponse(
                name = "Gaming",
                localisationKey = "hobby_gaming",
                numberOfSelections = 48000 + Random.nextInt(1, 1001)
            ),
            HobbyResponse(
                name = "Social Media",
                localisationKey = "hobby_social_media",
                numberOfSelections = 47000 + Random.nextInt(1, 1001)
            ),
            HobbyResponse(
                name = "Shopping",
                localisationKey = "hobby_shopping",
                numberOfSelections = 43000 + Random.nextInt(1, 1001)
            ),
            HobbyResponse(
                name = "Watching TV Series",
                localisationKey = "hobby_watching_tv_series",
                numberOfSelections = 42000 + Random.nextInt(1, 1001)
            ),
            HobbyResponse(
                name = "Exercise/Fitness",
                localisationKey = "hobby_exercise_fitness",
                numberOfSelections = 38000 + Random.nextInt(1, 1001)
            ),
            HobbyResponse(
                name = "Photography",
                localisationKey = "hobby_photography",
                numberOfSelections = 35000 + Random.nextInt(1, 1001)
            ),
            HobbyResponse(
                name = "Spending Time with Friends",
                localisationKey = "hobby_spending_time_with_friends",
                numberOfSelections = 34000 + Random.nextInt(1, 1001)
            ),
            HobbyResponse(
                name = "Sports",
                localisationKey = "hobby_sports",
                numberOfSelections = 32000 + Random.nextInt(1, 1001)
            ),
            HobbyResponse(
                name = "Eating Out",
                localisationKey = "hobby_eating_out",
                numberOfSelections = 31000 + Random.nextInt(1, 1001)
            ),
            HobbyResponse(
                name = "Walking",
                localisationKey = "hobby_walking",
                numberOfSelections = 30000 + Random.nextInt(1, 1001)
            ),
            HobbyResponse(
                name = "Swimming",
                localisationKey = "hobby_swimming",
                numberOfSelections = 28000 + Random.nextInt(1, 1001)
            ),
            HobbyResponse(
                name = "Dancing",
                localisationKey = "hobby_dancing",
                numberOfSelections = 26000 + Random.nextInt(1, 1001)
            ),
            HobbyResponse(
                name = "Hiking",
                localisationKey = "hobby_hiking",
                numberOfSelections = 25000 + Random.nextInt(1, 1001)
            ),
            HobbyResponse(
                name = "Baking",
                localisationKey = "hobby_baking",
                numberOfSelections = 24000 + Random.nextInt(1, 1001)
            ),
            HobbyResponse(
                name = "Cycling",
                localisationKey = "hobby_cycling",
                numberOfSelections = 23000 + Random.nextInt(1, 1001)
            ),
            HobbyResponse(
                name = "Gardening",
                localisationKey = "hobby_gardening",
                numberOfSelections = 22000 + Random.nextInt(1, 1001)
            ),
            HobbyResponse(
                name = "Drawing",
                localisationKey = "hobby_drawing",
                numberOfSelections = 20000 + Random.nextInt(1, 1001)
            ),
            HobbyResponse(
                name = "Yoga",
                localisationKey = "hobby_yoga",
                numberOfSelections = 19000 + Random.nextInt(1, 1001)
            ),
            HobbyResponse(
                name = "Playing Musical Instruments",
                localisationKey = "hobby_playing_musical_instruments",
                numberOfSelections = 18000 + Random.nextInt(1, 1001)
            ),
            HobbyResponse(
                name = "Writing",
                localisationKey = "hobby_writing",
                numberOfSelections = 16000 + Random.nextInt(1, 1001)
            ),
            HobbyResponse(
                name = "Painting",
                localisationKey = "hobby_painting",
                numberOfSelections = 15000 + Random.nextInt(1, 1001)
            ),
            HobbyResponse(
                name = "Camping",
                localisationKey = "hobby_camping",
                numberOfSelections = 14000 + Random.nextInt(1, 1001)
            ),
            HobbyResponse(
                name = "Running",
                localisationKey = "hobby_running",
                numberOfSelections = 13000 + Random.nextInt(1, 1001)
            ),
            HobbyResponse(
                name = "Fishing",
                localisationKey = "hobby_fishing",
                numberOfSelections = 12000 + Random.nextInt(1, 1001)
            ),
            HobbyResponse(
                name = "Volunteering",
                localisationKey = "hobby_volunteering",
                numberOfSelections = 11000 + Random.nextInt(1, 1001)
            )
        )
    }
    
    private fun HobbyResponse.toEntity(): HobbyEntity {
        return HobbyEntity(
            name = name,
            localisationKey = localisationKey,
            numberOfSelections = numberOfSelections
        )
    }
}

