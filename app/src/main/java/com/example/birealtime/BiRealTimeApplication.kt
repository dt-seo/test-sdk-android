package com.example.birealtime

import android.app.Application
import site.dmbi.analytics.DMBIAnalytics
import site.dmbi.analytics.DMBIConfiguration

class BiRealTimeApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        val config = DMBIConfiguration.Builder(
            siteId = "birealtime-test-v2",
            endpoint = "https://realtime.dmbi.site/e"
        )
            .debugLogging(true)
            .build()

        DMBIAnalytics.configure(this, config)
    }
}
