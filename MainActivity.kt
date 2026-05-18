package com.example.kurtiak

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Main Screen Layout
        setContentView(R.layout.activity_main)

        // Buttons
        val btnUpload = findViewById<Button>(R.id.btnUpload)
        val btnBrowse = findViewById<Button>(R.id.btnBrowse)
        val btnRequests = findViewById<Button>(R.id.btnRequests)

        // Upload Screen
        btnUpload.setOnClickListener {

            val intent = Intent(this, UploadActivity::class.java)

            startActivity(intent)
        }

        // Browse Screen
        btnBrowse.setOnClickListener {

            val intent = Intent(this, BrowseActivity::class.java)

            startActivity(intent)
        }

        // Requests Screen
        btnRequests.setOnClickListener {

            val intent = Intent(this, RequestsActivity::class.java)

            startActivity(intent)
        }
    }
}