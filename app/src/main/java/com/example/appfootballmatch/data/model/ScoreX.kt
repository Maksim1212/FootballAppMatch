package com.example.appfootballmatch.data.model


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ScoreX(
    @SerialName("duration")
    val duration: String?,
    @SerialName("fullTime")
    val fullTime: FullTime?,
    @SerialName("halfTime")
    val halfTime: HalfTime?,
    @SerialName("winner")
    val winner: String?
)
