package com.drawiin.myapplication.ui.forecast

import androidx.compose.ui.text.intl.Locale
import androidx.compose.ui.text.toLowerCase
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.drawiin.myapplication.core.ForecastModel
import com.drawiin.myapplication.core.ForecastRepository
import com.drawiin.myapplication.core.RetrofitFactory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ForecastState(
    val query: String = "",
    val result: ForecastModel? = null,
    val city: String = "",
    val weatherDescription: String = "",
    val loading: Boolean = false,
    val error: String? = null
)

class ForecastViewmodel(val repository: ForecastRepository) : ViewModel() {
    private val _state = MutableStateFlow(ForecastState())
    val state = _state.asStateFlow()

    fun onQueryChange(query: String) {
        _state.update {
            it.copy(
                query = query
            )
        }
    }

    fun getForecast() {
        viewModelScope.launch {
            val query = _state.value.query.trim().toLowerCase(Locale.current)
            _state.update {
                it.copy(loading = true)
            }
            repository.getCityCoordinates(query)
                .mapCatching { location ->
                    _state.update {
                        it.copy(city = location.results.firstOrNull()!!.name)
                    }
                    repository.getCurrentForecast(location)
                        .getOrThrow()
                }
                .onSuccess { forecast ->
                    _state.update {
                        it.copy(
                            result = forecast,
                            weatherDescription = getDescription(forecast.currentWeather.weatherCode)
                        )
                    }
                }
                .onFailure { error ->
                    _state.update {
                        it.copy(error = "Something went wrong!\ncheck your query")
                    }
                }
            _state.update {
                it.copy(loading = false)
            }
        }
    }

    private fun getDescription(code: Int): String {
        return if (code < 10) {
            "Hazy"
        } else {
            "Okay"
        }

    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val service = RetrofitFactory.getForecastService()
                val repository = ForecastRepository(service)
                ForecastViewmodel(
                    repository = repository
                )
            }
        }
    }
}