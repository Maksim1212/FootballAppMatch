package com.example.appfootballmatch.data.model


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Referee(
    @SerialName("id")
    val id: Int?,
    @SerialName("name")
    val name: String?,
    @SerialName("nationality")
    val nationality: String?,
    @SerialName("type")
    val type: String?
)
