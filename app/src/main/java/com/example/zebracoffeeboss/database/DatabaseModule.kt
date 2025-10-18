package com.example.zebracoffeeboss.database

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import com.example.database.AppDatabase
import org.koin.dsl.module

val databaseModule = module {
    single<SqlDriver> { AndroidSqliteDriver(AppDatabase.Schema, get(), "zebraDatabase.db") }

    single {
        AppDatabase(get())
    }
}
