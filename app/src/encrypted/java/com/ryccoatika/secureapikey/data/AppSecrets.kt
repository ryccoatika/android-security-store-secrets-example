package com.ryccoatika.secureapikey.data

import android.util.Base64
import javax.crypto.Cipher
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.spec.SecretKeySpec

object AppSecrets {
    private const val AES_KEY = "your-app-aes-key"
    private const val API_KEY = "sZje3m2ZS4csu2PEfi1WinONrPH+gKlco/VEwUByVcefoOTgL1e7Vw=="
    private const val WEATHER_ENDPOINT = "dQyGBkkwBWDesyxH5B6pLgQ9o23WKjxt9gR8G02nfw322M3/QGWkcj2mWbEe"
    private const val BASE_URL = "85CaxrBYFRbkLkl+8Jm0lVRE4Lhckpt3MiymnQH+IEWlt1/qdLYv18InynjXzyHYQN7291TeSI2kcg=="

    fun getApiKey(): String = decryptAes(AES_KEY, API_KEY)
    fun getWeatherEndpoint(): String = decryptAes(AES_KEY, WEATHER_ENDPOINT)
    fun getBaseUrl(): String = decryptAes(AES_KEY, BASE_URL)

    private fun decryptAes(key: String, base64IvAndCiphertext: String): String {
        val secretKey = SecretKeySpec(key.toByteArray(), "AES")
        val combined = Base64.decode(base64IvAndCiphertext, Base64.NO_WRAP)

        val ivLength = 12
        require(combined.size > ivLength) { "Invalid input: too short" }

        val iv = combined.copyOfRange(0, ivLength)
        val ciphertext = combined.copyOfRange(ivLength, combined.size)

        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        val spec = GCMParameterSpec(128, iv)
        cipher.init(Cipher.DECRYPT_MODE, secretKey, spec)

        val plainBytes = cipher.doFinal(ciphertext)
        return String(plainBytes, Charsets.UTF_8)
    }
}