package com.example.appfootballmatch.data.model


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AwayTeam(
    @SerialName("bench")
    val bench: List<Bench?>?,
    @SerialName("coach")
    val coach: Coach?,
    @SerialName("crest")
    val crest: String?,
    @SerialName("formation")
    val formation: String?,
    @SerialName("id")
    val id: Int?,
    @SerialName("leagueRank")
    val leagueRank: Int?,
    @SerialName("lineup")
    val lineup: List<Lineup?>?,
    @SerialName("name")
    val name: String?,
    @SerialName("shortName")
    val shortName: String?,
    @SerialName("tla")
    val tla: String?
)
