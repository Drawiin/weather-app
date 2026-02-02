package com.drawiin.myapplication.core

import com.google.gson.annotations.SerializedName


data class LocationResultModel(
    @SerializedName("results")
    val results: List<LocationModel>
)

data class LocationModel(
    val id: Int,
    val name: String,
    val latitude: Double,
    val longitude: Double
)