package com.ryccoatika.secureapikey.data

import com.ryccoatika.secureapikey.BuildConfig

object AppSecrets {
    fun getApiKey(): String = BuildConfig.API_KEY
    fun getWeatherEndpoint(): String = BuildConfig.WEATHER_ENDPOINT
    fun getBaseUrl(): String = BuildConfig.BASE_URL
}