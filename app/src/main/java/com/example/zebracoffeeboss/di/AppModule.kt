package com.example.zebracoffeeboss.di
import com.example.zebracoffeeboss.presentation.loginScreen.LoginRepository
import com.example.zebracoffeeboss.presentation.loginScreen.LoginViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {

    single {
        LoginRepository(get())
    }


    viewModel {
        LoginViewModel(get(), get())
    }


}