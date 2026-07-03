package com.example.taskmanager.core.datastore

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TokenManager @Inject constructor(
    @ApplicationContext private val context: Context
) {

    val Context.dataStore by preferencesDataStore(name = "auth_prefs")
    private val dataStore = context.dataStore

    companion object {
        private val ACCESS_TOKEN = stringPreferencesKey("access_token")
        private val REFRESH_TOKEN = stringPreferencesKey("refresh_token")
    }

    // Save token
    suspend fun saveAccessToken(token: String) {
        dataStore.edit { prefs ->
            prefs[ACCESS_TOKEN] = token
        }
    }

    suspend fun saveRefreshToken(token: String) {
        dataStore.edit { prefs ->
            prefs[REFRESH_TOKEN] = token
        }
    }

    // Get token
    fun getAccessToken(): String? {
        return runBlocking {
            dataStore.data.first()[ACCESS_TOKEN]
        }
    }

    fun getRefreshToken(): String? {
        return runBlocking {
            dataStore.data.first()[REFRESH_TOKEN]
        }
    }

    // Clear
    suspend fun clearTokens() {
        dataStore.edit { it.clear() }
    }
}