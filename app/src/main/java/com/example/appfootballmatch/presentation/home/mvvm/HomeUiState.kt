package com.example.appfootballmatch.presentation.home.mvvm

import androidx.compose.runtime.Stable

@Stable
sealed interface HomeUiState {

    @Stable
    data class Success(
        val list: List<Match>
    ) : HomeUiState {

        @Stable
        data class Match(
            val team1: String,
            val team2: String,
            val image1: String,
            val image2: String,
            val date: String,
            val time: String,
        )
    }

    @Stable
    data object Loading : HomeUiState

    @Stable
    data object Error : HomeUiState
}
