package com.example.apipokemones

import android.app.Application
import com.example.apipokemones.di.AppContainer

class PokeTrainerApp : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}