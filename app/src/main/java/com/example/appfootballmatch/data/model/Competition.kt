package com.example.appfootballmatch.data.model


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Competition(
    @SerialName("code")
    val code: String?,
    @SerialName("emblem")
    val emblem: String?,
    @SerialName("id")
    val id: Int?,
    @SerialName("name")
    val name: String?,
    @SerialName("type")
    val type: String?
)
