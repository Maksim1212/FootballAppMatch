package com.example.appfootballmatch.data.model


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Odds(
    @SerialName("awayWin")
    val awayWin: Double?,
    @SerialName("draw")
    val draw: Double?,
    @SerialName("homeWin")
    val homeWin: Double?
)
