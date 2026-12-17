package com.jetbrains.reptrack

import android.app.Application
import com.jetbrains.reptrack.core.di.doInitKoin

class RepTrackApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        doInitKoin(this)
    }
}