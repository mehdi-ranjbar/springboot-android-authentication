package com.example.mehdi.di

import com.example.mehdi.core.data.HttpClientFactory
import com.example.mehdi.data.repository.MainRepositoryImp
import com.example.mehdi.domain.repository.MainRepository
import com.example.mehdi.presentation.auth.login.components.LoginViewModel
import com.example.mehdi.presentation.auth.register.components.RegisterViewModel
import com.example.mehdi.presentation.auth.session.SessionViewModel
import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val appModule = module {
    single<HttpClient> {
        HttpClientFactory.create(
            engin = OkHttp.create(),
            context = androidContext()
        )
    }

    singleOf(::MainRepositoryImp){
        bind<MainRepository>()
    }

    viewModelOf(::RegisterViewModel)
    viewModelOf(::LoginViewModel)
    viewModelOf(::SessionViewModel)

}