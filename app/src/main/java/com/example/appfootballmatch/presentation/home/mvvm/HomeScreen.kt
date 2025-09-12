package com.example.appfootballmatch.presentation.home.mvvm

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appfootballmatch.ui.theme.AppFootballMatchTheme
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import coil.compose.rememberAsyncImagePainter
import androidx.compose.foundation.layout.*
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun HomeScreen(
    homeUiState: HomeUiState
) {
    when (homeUiState) {
        is HomeUiState.Loading -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        is HomeUiState.Error -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Произошла ошибка при загрузке данных",
                    color = Color.Red,
                    fontSize = 16.sp
                )
            }
        }

        is HomeUiState.Success -> {
            HomeSuccess(homeUiState = homeUiState)
        }
    }
}

@Composable
fun HomeSuccess(
    modifier: Modifier = Modifier,
    homeUiState: HomeUiState.Success
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(homeUiState.list) { match ->
            MatchCard(match = match)
        }
    }
}


@Composable
fun MatchCard(
    modifier: Modifier = Modifier,
    match: HomeUiState.Success.Match,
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
fun MatchDateTime(date: String, time: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = date, color = Color.White, fontSize = 12.sp)
        Text(text = time, color = Color.White, fontSize = 12.sp)
    }
}

@Composable
fun MatchTeam(team: String, imageUrl: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Image(
            painter = rememberAsyncImagePainter(imageUrl),
            contentDescription = team,
            modifier = Modifier.size(40.dp)
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = team, color = Color.White, fontSize = 12.sp)
    }
}

@Composable
@Preview(showBackground = true)
fun HomeSuccessPreview() {
    AppFootballMatchTheme {
        HomeSuccess(
            homeUiState = HomeUiState.Success(
                listOf(
                    HomeUiState.Success.Match(
                        team1 = "Chelsea",
                        team2 = "Leicester",
                        image1 = "https://crests.football-data.org/61.svg",
                        image2 = "https://crests.football-data.org/338.svg",
                        date = "2025-08-31",
                        time = "16:00"
                    )
                )
            )
        )
    }
}
