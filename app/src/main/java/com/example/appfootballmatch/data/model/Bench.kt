package com.example.appfootballmatch.data.model


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Bench(
    @SerialName("id")
    val id: Int?,
    @SerialName("name")
    val name: String?,
    @SerialName("position")
    val position: String?,
    @SerialName("shirtNumber")
    val shirtNumber: Int?
)
