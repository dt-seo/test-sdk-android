package com.example.birealtime

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import site.dmbi.analytics.DMBIAnalytics
import java.text.SimpleDateFormat
import java.util.*

class ThirdActivity : AppCompatActivity() {

    private lateinit var tvEventLog: TextView
    private val eventLog = StringBuilder()
    private val timeFormat = SimpleDateFormat("HH:mm:ss", Locale.getDefault())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_third)

        tvEventLog = findViewById(R.id.tvEventLog)

        // Screen view tracking
        trackAndLog("screen_view", "Custom Events Sayfası açıldı")
        DMBIAnalytics.trackScreen(
            name = "ThirdActivity",
            url = "/custom-events",
            title = "Custom Events Test"
        )

        // Login Event
        findViewById<Button>(R.id.btnLogin).setOnClickListener {
            trackAndLog("login", "Kullanıcı giriş yaptı - user_id: user_12345")
            DMBIAnalytics.setLoggedIn(true)
            DMBIAnalytics.trackEvent(
                name = "login",
                properties = mapOf(
                    "user_id" to "user_12345",
                    "method" to "email"
                )
            )
        }

        // Logout Event
        findViewById<Button>(R.id.btnLogout).setOnClickListener {
            trackAndLog("logout", "Kullanıcı çıkış yaptı")
            DMBIAnalytics.setLoggedIn(false)
            DMBIAnalytics.trackEvent(
                name = "logout",
                properties = mapOf(
                    "user_id" to "user_12345"
                )
            )
        }

        // Purchase Event
        findViewById<Button>(R.id.btnPurchase).setOnClickListener {
            trackAndLog("purchase", "Satın alma yapıldı - 99.99 TL")
            DMBIAnalytics.trackEvent(
                name = "purchase",
                properties = mapOf(
                    "product_id" to "prod_abc",
                    "product_name" to "Premium Üyelik",
                    "price" to "99.99",
                    "currency" to "TRY"
                )
            )
        }

        // Share Event
        findViewById<Button>(R.id.btnShare).setOnClickListener {
            trackAndLog("share", "İçerik paylaşıldı - Twitter")
            DMBIAnalytics.trackEvent(
                name = "share",
                properties = mapOf(
                    "content_type" to "article",
                    "content_id" to "article_456",
                    "platform" to "twitter"
                )
            )
        }

        // Flush Events
        findViewById<Button>(R.id.btnFlush).setOnClickListener {
            trackAndLog("flush", "⚡ Tüm event'ler sunucuya gönderiliyor...")
            DMBIAnalytics.flush()
            trackAndLog("flush", "✅ Gönderildi! (Endpoint: realtime.dmbi.site)")
        }

        // Back Button
        findViewById<Button>(R.id.btnBack).setOnClickListener {
            finish()
        }
    }

    private fun trackAndLog(eventType: String, message: String) {
        val time = timeFormat.format(Date())
        val logEntry = "[$time] $eventType: $message\n"
        eventLog.insert(0, logEntry)
        tvEventLog.text = eventLog.toString()
    }
}
