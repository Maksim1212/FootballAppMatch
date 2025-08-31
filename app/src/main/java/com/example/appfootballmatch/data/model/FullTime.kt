package com.example.appfootballmatch.data.model


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class FullTime(
    @SerialName("away")
    val away: Int?,
    @SerialName("home")
    val home: Int?
)
