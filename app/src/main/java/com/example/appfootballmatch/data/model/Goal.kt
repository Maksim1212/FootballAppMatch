package com.example.appfootballmatch.data.model


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Goal(
    @SerialName("assist")
    val assist: Any?,
    @SerialName("injuryTime")
    val injuryTime: Any?,
    @SerialName("minute")
    val minute: Int?,
    @SerialName("score")
    val score: Score?,
    @SerialName("scorer")
    val scorer: Scorer?,
    @SerialName("team")
    val team: Team?,
    @SerialName("type")
    val type: String?
)
