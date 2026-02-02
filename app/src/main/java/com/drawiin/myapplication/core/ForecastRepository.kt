package com.drawiin.myapplication.core

class ForecastRepository(
    private val service: ForecastService
) {
    suspend fun getCityCoordinates(cityQuery: String): Result<LocationResultModel> {
        return runCatching {
            service.getCityLocation(cityQuery)
        }
    }

    suspend fun getCurrentForecast(location: LocationResultModel): Result<ForecastModel> {
        return runCatching {
            val firstLocation = location.results.firstOrNull()!!
            service.getCityForecast(
                latitude = firstLocation.latitude,
                longitude = firstLocation.longitude,
                currentWeather = true
            )
        }
    }
}