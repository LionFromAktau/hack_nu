package com.example.zebracoffeeboss

import android.app.Application
import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import com.example.zebracoffeeboss.remote.networkModule
import com.example.zebracoffeeboss.database.databaseModule
import com.example.zebracoffeeboss.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin


val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class ZebraCoffeeBossApplication: Application() {

    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@ZebraCoffeeBossApplication)
            modules(networkModule)
            modules(databaseModule)
            modules(appModule)
        }
    }
}