package com.example.birealtime

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import site.dmbi.analytics.DMBIAnalytics
import java.text.SimpleDateFormat
import java.util.*

class SecondActivity : AppCompatActivity() {

    private lateinit var tvEventLog: TextView
    private val eventLog = StringBuilder()
    private val timeFormat = SimpleDateFormat("HH:mm:ss", Locale.getDefault())

    // Simulated video data
    private val videoId = "video_123"
    private val videoTitle = "Test Video"
    private val videoDuration = 120f // 2 minutes (Float)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        tvEventLog = findViewById(R.id.tvEventLog)

        // Screen view tracking
        trackAndLog("screen_view", "Video Sayfası açıldı")
        DMBIAnalytics.trackScreen(
            name = "SecondActivity",
            url = "/video",
            title = "Video Test Sayfası"
        )

        // Video Play
        findViewById<Button>(R.id.btnVideoPlay).setOnClickListener {
            trackAndLog("video_play", "Video başlatıldı - ID: $videoId")
            DMBIAnalytics.trackVideoPlay(
                videoId = videoId,
                title = videoTitle,
                duration = videoDuration
            )
        }

        // Video Pause
        findViewById<Button>(R.id.btnVideoPause).setOnClickListener {
            trackAndLog("video_pause", "Video duraklatıldı - Position: 30s")
            DMBIAnalytics.trackVideoPause(
                videoId = videoId,
                position = 30f
            )
        }

        // Video Progress 25%
        findViewById<Button>(R.id.btnVideoProgress25).setOnClickListener {
            trackAndLog("video_progress", "Video %25 izlendi")
            DMBIAnalytics.trackVideoProgress(
                videoId = videoId,
                position = 30f,
                percent = 25
            )
        }

        // Video Progress 50%
        findViewById<Button>(R.id.btnVideoProgress50).setOnClickListener {
            trackAndLog("video_progress", "Video %50 izlendi")
            DMBIAnalytics.trackVideoProgress(
                videoId = videoId,
                position = 60f,
                percent = 50
            )
        }

        // Video Progress 75%
        findViewById<Button>(R.id.btnVideoProgress75).setOnClickListener {
            trackAndLog("video_progress", "Video %75 izlendi")
            DMBIAnalytics.trackVideoProgress(
                videoId = videoId,
                position = 90f,
                percent = 75
            )
        }

        // Video Complete
        findViewById<Button>(R.id.btnVideoComplete).setOnClickListener {
            trackAndLog("video_complete", "Video tamamlandı!")
            DMBIAnalytics.trackVideoComplete(
                videoId = videoId,
                duration = videoDuration
            )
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
