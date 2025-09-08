package com.dataspeed

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.TextView
import com.dataspeed.utils.NetworkUtils

class SpeedTestActivity : AppCompatActivity() {
    private lateinit var resultText: TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_speed_test)

        resultText = findViewById(R.id.txtSpeedResult)
        val btnTest = findViewById<Button>(R.id.btnRunSpeedTest)

        btnTest.setOnClickListener {
            resultText.text = "Testing..."
            Thread {
                val speed = NetworkUtils.measureDownloadSpeed("https://speed.hetzner.de/100MB.bin")
                runOnUiThread {
                    resultText.text = "Download Speed: $speed Mbps"
                }
            }.start()
        }
    }
}