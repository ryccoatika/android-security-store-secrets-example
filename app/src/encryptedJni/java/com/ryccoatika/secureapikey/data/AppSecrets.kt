package com.ryccoatika.secureapikey.data

object AppSecrets {

    init {
        System.loadLibrary("secrets")
    }

    external fun getApiKey(): String
    external fun getWeatherEndpoint(): String
    external fun getBaseUrl(): String
}