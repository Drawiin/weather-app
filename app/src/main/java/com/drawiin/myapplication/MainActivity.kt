package com.drawiin.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.drawiin.myapplication.ui.forecast.ForecastViewmodel
import com.drawiin.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                ForecastScreen()
            }
        }
    }
}


@Composable
fun ForecastScreen(viewmodel: ForecastViewmodel = viewModel(factory = ForecastViewmodel.Factory)) {
    val state = viewmodel.state.collectAsStateWithLifecycle()
    val stateValue = state.value

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        topBar = {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextField(value = stateValue.query, onValueChange = viewmodel::onQueryChange)
                Button(onClick = viewmodel::getForecast) {
                    Icon(imageVector = Icons.Default.Search, contentDescription = null)
                }
            }
        }) { innerPadding ->


        Column(
            Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            when {
                stateValue.loading -> CircularProgressIndicator()
                stateValue.error != null -> Text(
                    stateValue.error,
                    style = MaterialTheme.typography.displaySmall.copy(color = MaterialTheme.colorScheme.error)
                )

                stateValue.result == null -> Text(
                    "Perform a search",
                    style = MaterialTheme.typography.displaySmall
                )

                else -> Card(elevation = CardDefaults.elevatedCardElevation()) {
                    Column(
                        Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.Start
                    ) {
                        Text(
                            "City: ${stateValue.city}",
                            style = MaterialTheme.typography.displaySmall
                        )
                        Text(
                            "Temperature ${stateValue.result.currentWeather.temperature} ${stateValue.result.units.temperature}",
                            style = MaterialTheme.typography.bodyLarge
                        )
                        WeatherCode(stateValue.weatherDescription)
                    }
                }
            }

        }
    }
}

@Composable
fun WeatherCode(description: String) {
    Text("Weather is: $description", style = MaterialTheme.typography.bodyLarge)
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyApplicationTheme {

    }
}