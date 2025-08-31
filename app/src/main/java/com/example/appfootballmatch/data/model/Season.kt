package com.example.appfootballmatch.data.model


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Season(
    @SerialName("currentMatchday")
    val currentMatchday: Int?,
    @SerialName("endDate")
    val endDate: String?,
    @SerialName("id")
    val id: Int?,
    @SerialName("stages")
    val stages: List<String?>?,
    @SerialName("startDate")
    val startDate: String?,
    @SerialName("winner")
    val winner: Any?
)
