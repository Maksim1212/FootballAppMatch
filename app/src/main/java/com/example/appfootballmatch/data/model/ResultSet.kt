package com.example.appfootballmatch.data.model


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ResultSet(
    @SerialName("competitions")
    val competitions: String?,
    @SerialName("count")
    val count: Int?,
    @SerialName("first")
    val first: String?,
    @SerialName("last")
    val last: String?,
    @SerialName("played")
    val played: Int?
)
