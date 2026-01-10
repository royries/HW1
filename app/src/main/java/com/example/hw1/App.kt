package com.example.hw1

import android.app.Application
import com.example.hw1.utilities.LoadImages
import com.example.hw1.utilities.SharedPreferencesManager
import com.example.hw1.utilities.SignalsManagers

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        SharedPreferencesManager.init(this)
        SignalsManagers.init(this)
    }
}