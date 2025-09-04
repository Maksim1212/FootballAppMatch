package com.example.appfootballmatch.presentation.home.mvi

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.appfootballmatch.domain.entity.MatchInformationEntity
import com.example.appfootballmatch.domain.usecase.GetMatchInformationUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModelMVI(
    private val matchInformationUseCase: GetMatchInformationUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(HomeUiStateMVI())
    val state: StateFlow<HomeUiStateMVI> = _state.asStateFlow()

    fun handleIntent(intent: HomeIntent) {
        when (intent) {
            is HomeIntent.LoadMatches -> loadMatches()
        }
    }

    private fun loadMatches() {
        viewModelScope.launch {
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
                    handleMatchesLoaded(matchList)
                }
        }
    }

    private fun handleMatchesLoaded(matchList: List<MatchInformationEntity>) {
        val mappedMatches = matchList.map { it.toHomeMatch() }

        _state.update {
            it.copy(
                isLoading = false,
                matches = mappedMatches,
                errorMessage = null
            )
        }
    }

    private fun MatchInformationEntity.toHomeMatch(): HomeMatch {
        return HomeMatch(
            team1 = team1,
            team2 = team2,
            image1 = image1,
            image2 = image2,
            date = date,
            time = time
        )
    }
}
