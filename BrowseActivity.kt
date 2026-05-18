package com.example.kurtiak

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class BrowseActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_browse)

        val listView = findViewById<ListView>(R.id.listViewScraps)

        val scraps = arrayOf(
            "Cotton - 1 Meter - Bangalore",
            "Silk - 0.5 Meter - Mysore",
            "Wool - 2 Meter - Chennai",
            "Denim - 1.5 Meter - Hyderabad"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            scraps
        )

        listView.adapter = adapter

        listView.setOnItemClickListener { _, _, position, _ ->

            Toast.makeText(
                this,
                "Request Sent for ${scraps[position]}",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}