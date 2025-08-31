package com.example.appfootballmatch.data.repository

import android.os.Build
import androidx.annotation.RequiresApi
import com.example.appfootballmatch.data.model.MatchResponse
import com.example.appfootballmatch.data.remote.FootballApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class FootballRepository(
    private val footballApi: FootballApi
) {

    @RequiresApi(Build.VERSION_CODES.O)
    fun getInformationOfMatch(): Flow<MatchResponse> = flow {
        val today = LocalDate.now()
        val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
        val from = today.format(formatter)
        val to = today.plusDays(10).format(formatter)

        emit(
            footballApi.getMatches(competitions = "PL", dateFrom = from, dateTo = to)
        )
    }
}
