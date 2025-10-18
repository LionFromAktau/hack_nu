package com.example.zebracoffeeboss.remote

import com.example.zebracoffeeboss.remote.entity.UserEntity
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query
import retrofit2.Response

interface ApiService {
    @GET("users")
    suspend fun getUser(
        @Query("phone") phone: String,
        @Query("password") password: String
    ): Response<UserEntity>

    @GET("users/{id}")
    suspend fun getUser(
        @Path("id") id: String
    ): Response<UserEntity>
}
