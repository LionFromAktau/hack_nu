package com.example.zebracoffeeboss.presentation.loginScreen

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.zebracoffeeboss.remote.entity.UserEntity
import com.example.zebracoffeeboss.utils.DataStoreHelper
import com.example.zebracoffeeboss.utils.Resource
import com.example.zebracoffeeboss.utils.handleResponse
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class LoginViewModel(
    private val dataStoreHelper: DataStoreHelper,
    private val repository: LoginRepository
): ViewModel() {
    val userEntity = MutableStateFlow<Resource<UserEntity>>(Resource.Unspecified)

    var login by mutableStateOf("+712345678901")
        private set
    var password by mutableStateOf("P@ssw0rd")
        private set

    init {
        val id = dataStoreHelper.getId()
        id?.let {
            getUser(it)
        }
    }

    fun updateLogin(value: String){
        login = value
    }

    fun updatePassword(value: String){
        password = value
    }

    fun submitLogin() = viewModelScope.launch{
        userEntity.value = Resource.Loading
        val response = repository.getUser(login, password)
        response.handleResponse(
            onSuccess = { user ->
                userEntity.value = Resource.Success(user)
                dataStoreHelper.saveId(user.id)
                login = ""
                password = ""
            },
            onFailure = { fail ->
                println(">>> $fail")
                userEntity.value = Resource.Failure(fail)
            }
        )
    }

    fun getUser(id: String) = viewModelScope.launch{
        val response = repository.getUser(id)
        userEntity.value = Resource.Loading
        response.handleResponse(
            onSuccess = { user -> userEntity.value = Resource.Success(user)},
            onFailure = { exception -> userEntity.value = Resource.Failure(exception)}
        )
    }


}