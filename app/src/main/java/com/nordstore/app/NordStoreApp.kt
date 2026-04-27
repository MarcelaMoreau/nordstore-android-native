package com.nordstore.app

import android.app.Application
import com.uxcam.UXCam
import com.uxcam.datamodel.UXConfig

class NordStoreApp : Application() {
    override fun onCreate() {
        super.onCreate()
        val appKey = BuildConfig.UXCAM_APP_KEY
        if (appKey.isNotBlank()) {
            val config = UXConfig.Builder(appKey)
                .enableIntegrationLogging(true)
                .build()
            UXCam.startWithConfiguration(config)
        }
    }
}