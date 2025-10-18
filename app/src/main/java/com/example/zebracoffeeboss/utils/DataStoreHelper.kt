package com.example.zebracoffeeboss.utils

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import com.example.zebracoffeeboss.dataStore
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import kotlin.collections.get




class DataStoreHelper(private val context: Context)  {
    val USER_ID = stringPreferencesKey("user_id")

    fun getId(): String? = runBlocking { context.dataStore.data.first()[USER_ID] }

    fun saveId(id: String){
        runBlocking {
            context.dataStore.edit { prefs ->
                prefs[USER_ID] = id
            }
        }
    }


}