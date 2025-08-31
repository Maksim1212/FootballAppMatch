package com.example.appfootballmatch.data.model


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class MatchResponse(
    @SerialName("filters")
    val filters: Filters?,
    @SerialName("matches")
    val matches: List<Matche>?,
    @SerialName("resultSet")
    val resultSet: ResultSet?
)
