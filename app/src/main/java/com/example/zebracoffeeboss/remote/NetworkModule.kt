package com.example.zebracoffeeboss.remote

import android.util.Log
import com.chuckerteam.chucker.api.ChuckerCollector
import com.chuckerteam.chucker.api.ChuckerInterceptor
import com.example.zebracoffeeboss.utils.DataStoreHelper
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import retrofit2.Retrofit
import java.util.concurrent.TimeUnit

val networkModule = module {
    factory { httpClient() }

    single { ChuckerCollector(androidContext()) }

    single {
        ChuckerInterceptor.Builder(androidContext())
            .collector(get())
            .build()
    }

    single { DataStoreHelper(get()) }

    single {
        OkHttpClient.Builder()
            .connectTimeout(20, TimeUnit.SECONDS)  // Connection timeout
            .readTimeout(20, TimeUnit.SECONDS)     // Read timeout
            .writeTimeout(20, TimeUnit.SECONDS)
            .addInterceptor(HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            })
            .addInterceptor(BasicAuthInterceptor("hacknu", "25hacknu"))
            .addInterceptor(get<ChuckerInterceptor>())
            .build()
    }

    // Provide Json configuration as a separate dependency
    single {
        Json {
            ignoreUnknownKeys = true // allows extra fields in API responses
            isLenient = true
            encodeDefaults = true
            coerceInputValues = true // helps with type mismatches
            explicitNulls = false // don't serialize null values
        }
    }

    single<ApiService> {
        val contentType = "application/json".toMediaType()
        val json = get<Json>()

        val retrofit = Retrofit.Builder()
            .baseUrl("http://91.99.58.184:8081/api/v1/")
            .client(get<OkHttpClient>())
            .addConverterFactory(json.asConverterFactory(contentType))
            .build()

        retrofit.create(ApiService::class.java)
    }
}

fun httpClient() = HttpClient(OkHttp) {
    engine {
        config {
            followRedirects(true)
            connectTimeout(30, TimeUnit.SECONDS)
            readTimeout(30, TimeUnit.SECONDS)        }
    }


    install(ContentNegotiation) {
        json(
            Json {
                encodeDefaults = true
                ignoreUnknownKeys = true
                coerceInputValues = true
            }
        )
    }

    install(Logging) {
        logger = object : Logger {
            override fun log(message: String) {
                Log.v("Logger Ktor Network =>", message)
            }
        }
        level = LogLevel.ALL
    }
}