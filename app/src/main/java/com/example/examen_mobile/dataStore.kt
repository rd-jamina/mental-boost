package com.example.examen_mobile


import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "users_prefs")

object UserManager {
    private val USERS_KEY = stringPreferencesKey("users")
    private val gson = Gson()

    fun getUsers(context: Context): Flow<List<User>> {
        return context.dataStore.data.map { prefs ->
            val json = prefs[USERS_KEY]
            if (!json.isNullOrBlank()) {
                val type = object : TypeToken<List<User>>() {}.type
                gson.fromJson(json, type)
            } else {
                emptyList()
            }
        }
    }

    suspend fun saveUsers(context: Context, users: List<User>) {
        val json = gson.toJson(users)
        context.dataStore.edit { prefs ->
            prefs[USERS_KEY] = json
        }
    }
}
