package com.example.appfootballmatch.data.model


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Filters(
    @SerialName("dateFrom")
    val dateFrom: String?,
    @SerialName("dateTo")
    val dateTo: String?,
    @SerialName("permission")
    val permission: String?
)
