package com.example.appfootballmatch.presentation.home.mvi

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.appfootballmatch.ui.theme.AppFootballMatchTheme
import org.koin.androidx.compose.koinViewModel
import androidx.compose.runtime.getValue
import androidx.compose.ui.tooling.preview.Preview
import com.example.appfootballmatch.presentation.home.mvvm.MatchDateTime
import com.example.appfootballmatch.presentation.home.mvvm.MatchTeam

@Composable
fun HomeScreenMVI(viewModel: HomeViewModelMVI = koinViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.dispatch(HomeIntent.LoadMatches)
    }

    when {
        state.isLoading -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }

        state.errorMessage != null -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(text = state.errorMessage ?: "", color = Color.Red)
            }
        }

        else -> {
            HomeSuccessMVI(matches = state.matches)
        }
    }
}

@Composable
fun HomeSuccessMVI(
    modifier: Modifier = Modifier,
    matches: List<HomeMatch>
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(
            items = matches,
            key = { match -> match.date }
        ) { match ->
            MatchCard(match = match)
        }
    }
}

@Composable
fun MatchCard(
    modifier: Modifier = Modifier,
    match: HomeMatch
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(Color.DarkGray)
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            MatchTeam(team = match.team1, imageUrl = match.image1)
            MatchDateTime(date = match.date, time = match.time)
            MatchTeam(team = match.team2, imageUrl = match.image2)
        }
    }
}

@Composable
@Preview(showBackground = true)
fun HomeSuccessMVIPreview() {
    AppFootballMatchTheme {
        HomeSuccessMVI(
            matches = listOf(
                HomeMatch(
                    team1 = "Chelsea",
                    team2 = "Leicester",
                    image1 = "https://crests.football-data.org/61.svg",
                    image2 = "https://crests.football-data.org/338.svg",
                    date = "2025-08-31",
                    time = "16:00"
                )
            )

        )
    }
}
