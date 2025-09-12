package com.example.appfootballmatch.presentation.home.mvi

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.StateFlow

class HomeViewModelMVI(
    private val store: HomeStoreMVI
) : ViewModel() {

    val state: StateFlow<HomeUiStateMVI> = store.state

    fun dispatch(intent: HomeIntent) {
        store.dispatch(intent)
    }
}
