package com.example.appfootballmatch.koin

import com.example.appfootballmatch.data.remote.FootballApi
import com.example.appfootballmatch.data.repository.FootballRepository
import com.example.appfootballmatch.domain.usecase.GetMatchInformationUseCase
import com.example.appfootballmatch.presentation.home.HomeViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

val appModule = module {

    single {
        Retrofit.Builder()
            .baseUrl("https://api.football-data.org/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(FootballApi::class.java)
    }

    single { FootballRepository(get()) }

    single { GetMatchInformationUseCase(get()) }

    viewModel { HomeViewModel(get()) }
}
