package com.example.appfootballmatch.data.remote

import com.example.appfootballmatch.data.model.MatchResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface FootballApi {
    @GET("v4/matches")
    suspend fun getMatches(
        @Query("competitions") competitions: String = "FL1",
        @Query("dateFrom") dateFrom: String,
        @Query("dateTo") dateTo: String
    ): MatchResponse
}
