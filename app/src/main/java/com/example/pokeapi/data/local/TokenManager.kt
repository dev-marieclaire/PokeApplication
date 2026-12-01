package com.example.pokeapi.data.local

import android.content.Context
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore

private val Context.dataStore by preferencesDataStore("session")

class TokenManager(private val context: Context)
{
    private val token = stringPreferencesKey("access_token")
    private val trainer_id = intPreferencesKey("trainer_id")
}