package com.example.appfootballmatch.presentation.home.mvvm

import android.util.Log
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

class HomeViewModel(
    private val matchInformationUseCase: GetMatchInformationUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    fun loadInitialData() {
        viewModelScope.launch {
            matchInformationUseCase()
                .onStart {
                    Log.d("HomeViewModel", "Загрузка данных началась")
                    _uiState.update { HomeUiState.Loading }
                }
                .catch { e ->
                    Log.e("HomeViewModel", "Ошибка загрузки данных: ${e.localizedMessage}", e)
                    _uiState.update { HomeUiState.Error }
                }
                .collect { matchInfoList ->
                    Log.d("HomeViewModel", "Данные успешно получены: $matchInfoList")

                    val mappedMatches = matchInfoList.map { it.mapToUiModel() }

                    _uiState.update { HomeUiState.Success(mappedMatches) }

                    Log.d(
                        "HomeViewModel",
                        "Состояние обновлено: Success с ${mappedMatches.size} матчами"
                    )
                }
        }
    }

    private fun MatchInformationEntity.mapToUiModel(): HomeUiState.Success.Match {
        return HomeUiState.Success.Match(
            team1 = team1,
            team2 = team2,
            image1 = image1,
            image2 = image2,
            date = date,
            time = time
        )
    }
}
