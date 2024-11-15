package com.example.hotel.audit

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("guest-check-log", "engine ready=$ok ($message)") }
    }
}
