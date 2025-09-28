package com.ryccoatika.secureapikey

import android.app.Application
import com.google.firebase.Firebase
import com.google.firebase.remoteconfig.remoteConfig

class MyApp : Application() {
    override fun onCreate() {
        super.onCreate()

        Firebase.remoteConfig.fetchAndActivate()
    }
}