package com.ryccoatika.secureapikey.data

import com.google.firebase.Firebase
import com.google.firebase.remoteconfig.remoteConfig

object AppSecrets {
    fun getApiKey(): String = Firebase.remoteConfig.getString("API_KEY")
    fun getWeatherEndpoint(): String = Firebase.remoteConfig.getString("WEATHER_ENDPOINT")
    fun getBaseUrl(): String = Firebase.remoteConfig.getString("BASE_URL")
}