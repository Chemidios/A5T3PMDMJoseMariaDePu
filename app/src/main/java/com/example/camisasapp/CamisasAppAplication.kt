package com.example.camisasapp

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

// Esta anotación es la que inicia Hilt
@HiltAndroidApp
class CamisasAppApplication : Application()
    