package com.example.appfootballmatch.presentation.home.mvi

import com.example.appfootballmatch.domain.usecase.GetMatchInformationUseCase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeStoreMVI(
    private val matchInformationUseCase: GetMatchInformationUseCase
) {

    private val _state = MutableStateFlow(HomeUiStateMVI())
    val state: StateFlow<HomeUiStateMVI> = _state.asStateFlow()

    fun dispatch(intent: HomeIntent) {
        when (intent) {
            is HomeIntent.LoadMatches -> loadMatches()
        }
    }

    private fun loadMatches() {
        CoroutineScope(Dispatchers.IO).launch {
            matchInformationUseCase()
                .onStart {
                    _state.update { it.copy(isLoading = true, errorMessage = null) }
                }
                .catch { e ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = "Ошибка загрузки данных: ${e.localizedMessage ?: "неизвестно"}"
                        )
                    }
                }
                .collect { matchList ->
                    val mapped = matchList.map {
                        HomeMatch(
                            team1 = it.team1,
                            team2 = it.team2,
                            image1 = it.image1,
                            image2 = it.image2,
                            date = it.date,
                            time = it.time
                        )
                    }

                    _state.update {
                        it.copy(isLoading = false, matches = mapped, errorMessage = null)
                    }
                }
        }
    }
}
