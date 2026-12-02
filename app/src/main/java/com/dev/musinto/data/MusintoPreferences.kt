// File: MusintoPreferences.kt
package com.dev.musinto.data

import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "musinto_prefs")

class MusintoPreferences(private val context: Context) {

    companion object {
        val DARK_MODE_KEY = booleanPreferencesKey("dark_mode")
        val LIKED_SONGS_KEY = stringSetPreferencesKey("liked_song_ids")
        val SELECTED_LANGS_KEY = stringSetPreferencesKey("selected_languages")
        val ONBOARDING_DONE_KEY = booleanPreferencesKey("onboarding_done")
    }

    val isDarkModeFlow: Flow<Boolean?> = context.dataStore.data.map { prefs ->
        prefs[DARK_MODE_KEY]
    }

    val likedSongIdsFlow: Flow<Set<String>> = context.dataStore.data.map { prefs ->
        prefs[LIKED_SONGS_KEY] ?: setOf("1", "3", "5")
    }

    suspend fun setDarkMode(enabled: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[DARK_MODE_KEY] = enabled
        }
    }

    suspend fun toggleLikedSong(songId: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[LIKED_SONGS_KEY] ?: setOf("1", "3", "5")
            prefs[LIKED_SONGS_KEY] = if (current.contains(songId)) {
                current - songId
            } else {
                current + songId
            }
        }
    }

    suspend fun saveSelectedLanguages(languages: Set<String>) {
        context.dataStore.edit { prefs ->
            prefs[SELECTED_LANGS_KEY] = languages
            prefs[ONBOARDING_DONE_KEY] = true
        }
    }
}
