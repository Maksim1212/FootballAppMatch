package com.example.appfootballmatch.data.model


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Scorer(
    @SerialName("id")
    val id: Int?,
    @SerialName("name")
    val name: String?
)
