package com.example.appfootballmatch.data.model


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Matche(
    @SerialName("area")
    val area: Area?,
    @SerialName("attendance")
    val attendance: Any?,
    @SerialName("awayTeam")
    val awayTeam: AwayTeam?,
    @SerialName("bookings")
    val bookings: List<Any?>?,
    @SerialName("competition")
    val competition: Competition?,
    @SerialName("goals")
    val goals: List<Goal>?,
    @SerialName("group")
    val group: String?,
    @SerialName("homeTeam")
    val homeTeam: HomeTeam?,
    @SerialName("id")
    val id: Int?,
    @SerialName("injuryTime")
    val injuryTime: Int?,
    @SerialName("lastUpdated")
    val lastUpdated: String?,
    @SerialName("matchday")
    val matchday: Int?,
    @SerialName("minute")
    val minute: String?,
    @SerialName("odds")
    val odds: Odds?,
    @SerialName("penalties")
    val penalties: List<Penalty>?,
    @SerialName("referees")
    val referees: List<Referee>?,
    @SerialName("score")
    val score: ScoreX?,
    @SerialName("season")
    val season: Season?,
    @SerialName("stage")
    val stage: String?,
    @SerialName("status")
    val status: String?,
    @SerialName("substitutions")
    val substitutions: List<Any?>?,
    @SerialName("utcDate")
    val utcDate: String?,
    @SerialName("venue")
    val venue: String?
)
