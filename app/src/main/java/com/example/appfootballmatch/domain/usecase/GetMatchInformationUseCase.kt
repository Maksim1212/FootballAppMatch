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
            response.matches?.map { match ->
                val home = match.homeTeam
                val away = match.awayTeam
                val utcDate = match.utcDate

                MatchInformationEntity(
                    team1 = home?.name.orEmpty(),
                    image1 = home?.crest.orEmpty(),
                    team2 = away?.name.orEmpty(),
                    image2 = away?.crest.orEmpty(),
                    date = utcDate?.toFormattedDate().orEmpty(),
                    time = utcDate?.toFormattedTime().orEmpty()
                )
            } ?: emptyList()
        }
    }
}

fun String.toFormattedDate(): String {
    return try {
        val dateTime = ZonedDateTime.parse(this)
        dateTime.toLocalDate()
            .format(DateTimeFormatter.ISO_LOCAL_DATE)
    } catch (e: Exception) {
        ""
    }
}

fun String.toFormattedTime(): String {
    return try {
        val dateTime = ZonedDateTime.parse(this)
        dateTime.toLocalTime()
            .withSecond(0)
            .withNano(0)
            .format(DateTimeFormatter.ofPattern("HH:mm"))
    } catch (e: Exception) {
        ""
    }
}
