package com.jetbrains.instructionaldesignpro

import android.app.Application
import com.jetbrains.instructionaldesignpro.di.initKoin

class MuseumApp : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin()
    }
}
