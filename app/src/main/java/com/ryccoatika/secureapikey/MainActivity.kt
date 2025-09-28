package com.ryccoatika.secureapikey

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ryccoatika.secureapikey.data.ApiHelper
import com.ryccoatika.secureapikey.ui.Weather
import com.ryccoatika.secureapikey.ui.theme.SecureApiKeyTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SecureApiKeyTheme {
                Main()
            }
        }
    }
}

@Composable
fun Main() {
    val coroutineScope = rememberCoroutineScope()
    var isLoading by remember { mutableStateOf(false) }
    var weather by remember { mutableStateOf(Weather.Empty) }

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding)
        ) {
            AnimatedVisibility(
                visible = isLoading
            ) {
                LinearProgressIndicator(
                    modifier = Modifier.fillMaxWidth()
                )
            }
            Button(
                onClick = {
                    isLoading = true
                    weather = Weather.Empty
                    coroutineScope.launch(Dispatchers.IO) {
                        weather = ApiHelper
                            .getInstance()
                            .getCurrentWeather(
                                latitude = -8.4553,
                                longitude = 114.7419
                            )
                    }.invokeOnCompletion {
                        isLoading = false
                    }
                },
                enabled = !isLoading,
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth()
            ) {
                Text("Fetch Bali Weather")
            }
            Text(
                text = """
                    Weather: ${weather.status}
                    Desc: ${weather.description}
                """.trimIndent(),
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }
    }
}
