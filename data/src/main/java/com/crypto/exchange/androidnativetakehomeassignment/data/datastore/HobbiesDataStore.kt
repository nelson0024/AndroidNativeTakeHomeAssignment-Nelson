package com.crypto.exchange.androidnativetakehomeassignment.data.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.squareup.moshi.Moshi
import com.squareup.moshi.Types
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.koin.core.annotation.Single

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = HobbiesDataStore.DATASTORE_NAME)

@Single
class HobbiesDataStore(
    private val context: Context,
    private val moshi: Moshi
) {
    private val selectedHobbiesKey = stringPreferencesKey(KEY_SELECTED_HOBBIES)
    
    private val stringListType = Types.newParameterizedType(List::class.java, String::class.java)
    private val stringListAdapter = moshi.adapter<List<String>>(stringListType)
    
    /**
     * Get selected hobby names as a Flow
     */
    fun getSelectedHobbyNames(): Flow<List<String>> {
        return context.dataStore.data.map { preferences ->
            val json = preferences[selectedHobbiesKey] ?: return@map emptyList()
            try {
                stringListAdapter.fromJson(json) ?: emptyList()
            } catch (e: Exception) {
                emptyList()
            }
        }
    }
    
    /**
     * Save selected hobby names
     */
    suspend fun saveSelectedHobbyNames(hobbyNames: List<String>) {
        context.dataStore.edit { preferences ->
            val json = stringListAdapter.toJson(hobbyNames)
            preferences[selectedHobbiesKey] = json
        }
    }
    
    /**
     * Clear all selected hobbies
     */
    suspend fun clearSelectedHobbies() {
        context.dataStore.edit { preferences ->
            preferences.remove(selectedHobbiesKey)
        }
    }
    
    companion object {
        const val DATASTORE_NAME = "hobbies_preferences"
        const val KEY_SELECTED_HOBBIES = "selected_hobbies"
    }
}

