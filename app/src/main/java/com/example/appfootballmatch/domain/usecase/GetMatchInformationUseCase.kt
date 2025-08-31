package com.example.appfootballmatch.domain.usecase

import com.example.appfootballmatch.data.repository.FootballRepository
import com.example.appfootballmatch.domain.entity.MatchInformationEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter

class GetMatchInformationUseCase(
    private val footballRepository: FootballRepository
) {

    operator fun invoke(): Flow<List<MatchInformationEntity>> {
        return footballRepository.getInformationOfMatch().map { response ->
            response.matches?.mapNotNull { match ->
                val home = match.homeTeam
                val away = match.awayTeam
                val dateTime = match.utcDate?.let { ZonedDateTime.parse(it) }

                val date = dateTime?.toLocalDate()
                    ?.format(DateTimeFormatter.ISO_LOCAL_DATE) ?: ""

                val time = dateTime?.toLocalTime()
                    ?.withSecond(0)?.withNano(0)
                    ?.format(DateTimeFormatter.ofPattern("HH:mm")) ?: ""

                MatchInformationEntity(
                    team1 = home?.name ?: "",
                    image1 = home?.crest ?: "",
                    team2 = away?.name ?: "",
                    image2 = away?.crest ?: "",
                    date = date,
                    time = time
                )
            } ?: emptyList()
        }
    }
}
