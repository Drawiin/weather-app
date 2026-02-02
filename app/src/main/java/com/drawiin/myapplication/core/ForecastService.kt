package com.drawiin.myapplication.core

import retrofit2.http.GET
import retrofit2.http.Query

interface ForecastService {
    @GET(locationURL)
    suspend fun getCityLocation(@Query("name") cityQuery: String): LocationResultModel

    @GET(forecastURL)
    suspend fun getCityForecast(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
        @Query("current_weather") currentWeather: Boolean
    ): ForecastModel
}