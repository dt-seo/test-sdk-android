package com.example.birealtime

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import site.dmbi.analytics.DMBIAnalytics
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : AppCompatActivity() {

    private lateinit var tvEventLog: TextView
    private val eventLog = StringBuilder()
    private val timeFormat = SimpleDateFormat("HH:mm:ss", Locale.getDefault())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvEventLog = findViewById(R.id.tvEventLog)

        // Screen view tracking
        trackAndLog("screen_view", "Ana Sayfa açıldı")
        DMBIAnalytics.trackScreen(
            name = "MainActivity",
            url = "/main",
            title = "Ana Sayfa"
        )

        // Screen View Button
        findViewById<Button>(R.id.btnTrackScreen).setOnClickListener {
            trackAndLog("screen_view", "Manuel screen view gönderildi")
            DMBIAnalytics.trackScreen(
                name = "ManualScreenView",
                url = "/manual",
                title = "Manuel Sayfa"
            )
        }

        // Click Event Button
        findViewById<Button>(R.id.btnTrackClick).setOnClickListener {
            trackAndLog("button_click", "Buton tıklandı - button_id: main_button")
            DMBIAnalytics.trackEvent(
                name = "button_click",
                properties = mapOf(
                    "button_id" to "main_button",
                    "screen" to "MainActivity"
                )
            )
        }

        // Navigate to Video Page
        findViewById<Button>(R.id.btnGoToVideo).setOnClickListener {
            trackAndLog("navigation", "Video sayfasına gidiliyor")
            startActivity(Intent(this, SecondActivity::class.java))
        }

        // Navigate to Custom Events Page
        findViewById<Button>(R.id.btnGoToCustom).setOnClickListener {
            trackAndLog("navigation", "Custom Events sayfasına gidiliyor")
            startActivity(Intent(this, ThirdActivity::class.java))
        }
    }

    private fun trackAndLog(eventType: String, message: String) {
        val time = timeFormat.format(Date())
        val logEntry = "[$time] $eventType: $message\n"
        eventLog.insert(0, logEntry)
        tvEventLog.text = eventLog.toString()
    }

    override fun onResume() {
        super.onResume()
        trackAndLog("lifecycle", "onResume - Sayfa aktif")
    }
}
