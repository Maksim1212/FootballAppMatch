package com.example.appfootballmatch.data.model


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Penalty(
    @SerialName("player")
    val player: Player?,
    @SerialName("scored")
    val scored: Boolean?,
    @SerialName("team")
    val team: Team?
)
