package com.example.appfootballmatch.presentation.home.mvi

sealed interface HomeIntent {
    data object LoadMatches : HomeIntent
}
