package com.example.appfootballmatch

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appfootballmatch.ui.theme.AppFootballMatchTheme
import androidx.compose.foundation.lazy.items

@Composable
fun HomeScreen(homeUiState: HomeUiState) {
    when (homeUiState) {
        HomeUiState.Error -> {

        }

        HomeUiState.Loading -> {

        }

        is HomeUiState.Success -> HomeSuccess(homeUiState = homeUiState)
    }
}

@Composable
fun HomeSuccess(modifier: Modifier = Modifier, homeUiState: HomeUiState.Success) {
    LazyColumn(
        modifier = modifier,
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
            .background(Color.Gray)
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
        ) {
            MatchTeam1(team1 = match.team1, image1 = match.image1)

            Spacer(modifier = Modifier.size(8.dp))

            MatchDateTime(date = match.date, time = match.time)

            Spacer(modifier = Modifier.size(8.dp))

            MatchTeam2(match.team2, match.image2)
        }
    }

}

@Composable
fun MatchDateTime(modifier: Modifier = Modifier, date: String, time: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = date, color = Color.White, fontSize = 12.sp
        )
        Text(
            text = time, color = Color.White, fontSize = 12.sp
        )
    }
}

@Composable
fun MatchTeam1(team1: String, image1: String) {
    Text(text = team1, color = Color.White)
    Spacer(modifier = Modifier.size(8.dp))
    Image(
        modifier = Modifier.size(32.dp),
        painter = painterResource(R.drawable.ic_launcher_background),
        contentDescription = ""
    )
}

@Composable
fun MatchTeam2(team2: String, image2: String) {
    Image(
        modifier = Modifier.size(32.dp),
        painter = painterResource(R.drawable.ic_launcher_background),
        contentDescription = ""
    )
    Spacer(modifier = Modifier.size(8.dp))
    Text(text = team2, color = Color.White)
}

@Preview(showBackground = true)
@Composable
fun HomeSuccessPreview() {
    AppFootballMatchTheme {
        HomeSuccess(
            homeUiState = HomeUiState.Success(
                listOf(
                    HomeUiState.Success.Match(
                        team1 = "Chelsea",
                        team2 = "Leicester",
                        image1 = "",
                        image2 = "",
                        date = "2000",
                        time = "228"
                    ),
                    HomeUiState.Success.Match(
                        team1 = "Chelsea",
                        team2 = "Leicester",
                        image1 = "",
                        image2 = "",
                        date = "2000",
                        time = "228"
                    ),
                    HomeUiState.Success.Match(
                        team1 = "Chelsea",
                        team2 = "Leicester",
                        image1 = "",
                        image2 = "",
                        date = "2000",
                        time = "228"
                    ),
                )
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
fun MatchCardPreview() {
    AppFootballMatchTheme {
        MatchCard(
            match = HomeUiState.Success.Match(
                team1 = "Chelsea",
                team2 = "Leicester",
                image1 = "",
                image2 = "",
                date = "2000",
                time = "228"
            ),
        )
    }
}
