package com.example.appfootballmatch.data.remote

import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import com.example.appfootballmatch.BuildConfig

object RetrofitContainer {

    private const val BASE_URL = "https://api.football-data.org/"

    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .client(
            OkHttpClient.Builder().addInterceptor { chain ->
                val request = chain.request().newBuilder()
                    .addHeader("X-Auth-Token", BuildConfig.API_KEY)
                    .build()
                chain.proceed(request)
            }.build()
        )
        .build()

    val api: FootballApi = retrofit.create(FootballApi::class.java)
}
