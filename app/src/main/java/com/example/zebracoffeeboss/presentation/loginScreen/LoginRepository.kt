package com.example.zebracoffeeboss.presentation.loginScreen

import com.example.zebracoffeeboss.remote.ApiService
import com.example.zebracoffeeboss.remote.entity.UserEntity
import com.example.zebracoffeeboss.utils.ApiResponse
import com.example.zebracoffeeboss.utils.safeAPIRequestCall

class LoginRepository(val api: ApiService)  {

    suspend fun getUser(phone: String, password: String): ApiResponse<UserEntity> = safeAPIRequestCall { api.getUser(phone, password) }


    suspend fun getUser(id: String): ApiResponse<UserEntity> =  safeAPIRequestCall { api.getUser(id) }

}