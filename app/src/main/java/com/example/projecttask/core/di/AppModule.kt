package com.example.projecttask.core.di

import com.example.projecttask.core.network.ApiService
import com.example.projecttask.core.repository.GithubRepositoryImpl
import com.example.projecttask.core.util.Constant
import com.example.projecttask.domain.GithubRepository
import com.example.projecttask.presentation.GithubViewModel
import com.google.gson.Gson
import okhttp3.OkHttpClient
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit


val diModule = module {

    single {
        val okHttpClientBuilder = OkHttpClient.Builder()
            .connectTimeout(60, TimeUnit.SECONDS)
            .readTimeout(60, TimeUnit.SECONDS)
            .writeTimeout(60, TimeUnit.SECONDS)

        okHttpClientBuilder.build()
    }

    single { Gson() }
    single { GsonConverterFactory.create(get()) }
    single {
        Retrofit.Builder()
            .addConverterFactory(GsonConverterFactory.create(get()))
            .baseUrl(Constant.BASE_URL)
            .client(get())
            .build()
    }

    single { get<Retrofit>().create(ApiService::class.java) }

    single<GithubRepository> { GithubRepositoryImpl(get()) }

    viewModel() { GithubViewModel(get()) }
}