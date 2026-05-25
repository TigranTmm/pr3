package com.example.pr3.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(
    name = "auth"
)

class TokenManager(
    private val context: Context
) {

    companion object {

        val TOKEN =
            stringPreferencesKey("token")
    }

    suspend fun saveToken(
        token: String
    ) {

        context.dataStore.edit {

            it[TOKEN] = token
        }
    }

    fun getToken() =
        context.dataStore.data.map {

            it[TOKEN]
        }

    suspend fun clearToken() {

        context.dataStore.edit {

            it.clear()
        }
    }
}