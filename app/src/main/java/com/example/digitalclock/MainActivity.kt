package com.example.digitalclock

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var timeText: TextView
    private lateinit var dateText: TextView
    private lateinit var formatButton: Button
    private lateinit var startStopButton: Button

    private val handler = Handler(Looper.getMainLooper())

    private var isRunning = true
    private var is24HourFormat = false

    private val clockRunnable = object : Runnable {
        override fun run() {
            updateClock()

            if (isRunning) {
                handler.postDelayed(this, 1000)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        timeText = findViewById(R.id.timeText)
        dateText = findViewById(R.id.dateText)
        formatButton = findViewById(R.id.formatButton)
        startStopButton = findViewById(R.id.startStopButton)

        updateClock()

        handler.post(clockRunnable)

        formatButton.setOnClickListener {
            is24HourFormat = !is24HourFormat

            if (is24HourFormat) {
                formatButton.text = "Switch to 12-Hour Format"
            } else {
                formatButton.text = "Switch to 24-Hour Format"
            }

            updateClock()
        }

        startStopButton.setOnClickListener {
            if (isRunning) {
                isRunning = false
                handler.removeCallbacks(clockRunnable)
                startStopButton.text = "Start Clock"
            } else {
                isRunning = true
                handler.post(clockRunnable)
                startStopButton.text = "Stop Clock"
            }
        }
    }

    private fun updateClock() {

        val currentDate = Date()

        val timeFormat = if (is24HourFormat) {
            SimpleDateFormat("HH:mm:ss", Locale.getDefault())
        } else {
            SimpleDateFormat("hh:mm:ss a", Locale.getDefault())
        }

        val dateFormat =
            SimpleDateFormat("EEEE, dd MMMM yyyy", Locale.getDefault())

        timeText.text = timeFormat.format(currentDate)
        dateText.text = dateFormat.format(currentDate)
    }

    override fun onPause() {
        super.onPause()
        handler.removeCallbacks(clockRunnable)
    }

    override fun onResume() {
        super.onResume()

        if (isRunning) {
            handler.post(clockRunnable)
        }
    }
}