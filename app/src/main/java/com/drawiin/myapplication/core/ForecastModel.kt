package com.drawiin.myapplication.core

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

data class ForecastModel(
    @SerializedName("current_weather")
    val currentWeather: WeatherModel,
    @SerializedName("current_weather_units")
    val units: WeatherUnits
)

data class WeatherModel(
    val temperature: Double,
    @SerializedName("weathercode")
    val weatherCode: Int
)

data class WeatherUnits(
    val temperature: String
)
