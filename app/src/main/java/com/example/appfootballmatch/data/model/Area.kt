package com.example.appfootballmatch.data.model


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Area(
    @SerialName("code")
    val code: String?,
    @SerialName("flag")
    val flag: String?,
    @SerialName("id")
    val id: Int?,
    @SerialName("name")
    val name: String?
)
