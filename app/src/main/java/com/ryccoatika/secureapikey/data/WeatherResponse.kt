package com.ryccoatika.secureapikey.data

import com.ryccoatika.secureapikey.ui.Weather
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class WeatherResponse(
    @SerialName("weather")
    val data: List<DataResponse>
) {

    @Serializable
    data class DataResponse(
        @SerialName("main")
        val status: String,
        @SerialName("description")
        val description: String,
    )

    fun toWeather(): Weather = Weather(
        status = data.firstOrNull()?.status ?: "-",
        description = data.firstOrNull()?.description ?: "-",
    )
}