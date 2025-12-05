package com.example.homework27.data.model

import com.google.gson.annotations.SerializedName

data class WorkspaceDto(
    val location: String?,
    @SerializedName("altitude_m")
    val altitudeM: Int?,
    val title: String?,
    val image: String?,
    val stars: Int?
)