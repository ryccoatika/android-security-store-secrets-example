package com.ryccoatika.secureapikey.data

import com.ryccoatika.secureapikey.ui.Weather
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.http.HttpStatusCode
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.InternalCoroutinesApi
import kotlinx.coroutines.internal.synchronized
import kotlinx.serialization.json.Json

class ApiHelper private constructor() {
    private val client: HttpClient = HttpClient(CIO) {
        install(ContentNegotiation) {
            json(
                json = Json { ignoreUnknownKeys = true }
            )
        }
    }

    suspend fun getCurrentWeather(latitude: Double, longitude: Double): Weather {
        val baseUrl = AppSecrets.getBaseUrl()
        val endpoint = AppSecrets.getWeatherEndpoint()
        val apiKey = AppSecrets.getApiKey()

        val url = "$baseUrl$endpoint?lat=$latitude&lon=$longitude&appid=$apiKey"

        val response = client.get(url)

        if (response.status == HttpStatusCode.OK) {
            val weatherResponse: WeatherResponse = response.body()
            return weatherResponse.toWeather()
        } else {
            return Weather.Empty
        }
    }

    companion object {
        @Volatile
        private var instance: ApiHelper? = null

        @OptIn(InternalCoroutinesApi::class)
        fun getInstance(): ApiHelper = instance ?: synchronized(this) {
            instance ?: ApiHelper().also { instance = it }
        }
    }
}