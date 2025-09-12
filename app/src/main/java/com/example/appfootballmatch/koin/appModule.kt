package com.example.appfootballmatch.koin

import com.example.appfootballmatch.BuildConfig
import com.example.appfootballmatch.data.remote.FootballApi
import com.example.appfootballmatch.data.repository.FootballRepository
import com.example.appfootballmatch.domain.usecase.GetMatchInformationUseCase
import com.example.appfootballmatch.presentation.home.mvi.HomeStoreMVI
import com.example.appfootballmatch.presentation.home.mvi.HomeViewModelMVI
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

val appModule = module {

    single {
        Interceptor { chain ->
            val newRequest = chain.request().newBuilder()
                .header("X-API-KEY", BuildConfig.API_KEY)
                .build()
            chain.proceed(newRequest)
        }
    }

    single {
        HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
    }

    single {
        OkHttpClient.Builder()
            .addInterceptor(get<Interceptor>())
            .addInterceptor(get<HttpLoggingInterceptor>())
            .build()
    }

    single {
        Retrofit.Builder()
            .client(get())
            .addConverterFactory(GsonConverterFactory.create())
            .baseUrl(BuildConfig.BASE_URL)
            .build()
    }

    single<FootballApi> {
        get<Retrofit>().create(FootballApi::class.java)
    }

    single { FootballRepository(get()) }
    single { GetMatchInformationUseCase(get()) }

    viewModel { HomeViewModelMVI(get()) }

    single { HomeStoreMVI(matchInformationUseCase = get()) }
}
