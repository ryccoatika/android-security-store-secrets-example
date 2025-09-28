package com.ryccoatika.secureapikey.ui

data class Weather(
    val status: String,
    val description: String,
) {
    companion object {
        val Empty = Weather(
            status = "-",
            description = "-"
        )
    }
}