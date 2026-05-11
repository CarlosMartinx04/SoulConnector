package com.explicyt.soulconnector

import android.app.Application
import com.cloudinary.android.MediaManager

/**
 * It runs when the application is opened.
 *
 */
class SoulConnectorApp: Application() {
    override fun onCreate() {
        super.onCreate()
        val config = mapOf(
            "cloud_name" to "db02somfx",
            "api_key" to "786262675958731",
            "api_secret" to "bocAX6TTATx_NJVMYMhkNUEVtG8",
        )

        MediaManager.init(this, config)
    }
}