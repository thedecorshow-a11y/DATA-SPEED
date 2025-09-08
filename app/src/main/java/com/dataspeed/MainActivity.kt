package com.dataspeed

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val speedTestButton = findViewById<Button>(R.id.btnSpeedTest)
        val dataMonitorButton = findViewById<Button>(R.id.btnDataMonitor)

        speedTestButton.setOnClickListener {
            startActivity(Intent(this, SpeedTestActivity::class.java))
        }

        dataMonitorButton.setOnClickListener {
            startActivity(Intent(this, DataMonitorActivity::class.java))
        }
    }
