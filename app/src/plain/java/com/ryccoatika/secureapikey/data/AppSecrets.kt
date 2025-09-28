package com.ryccoatika.secureapikey.data

object AppSecrets {
    fun getApiKey(): String = "your-api-key"
    fun getWeatherEndpoint(): String = "/data/2.5/weather"
    fun getBaseUrl(): String = "https://api.openweathermap.org"
}