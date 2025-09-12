package com.example.appfootballmatch.presentation.home.mvi

import androidx.compose.runtime.Stable

@Stable
data class HomeUiStateMVI(
    val isLoading: Boolean = true,
    val matches: List<HomeMatch> = emptyList(),
    val errorMessage: String? = null
)

@Stable
data class HomeMatch(
    val team1: String = "",
    val team2: String = "",
    val image1: String = "",
    val image2: String = "",
    val date: String = "",
    val time: String = "",
)
