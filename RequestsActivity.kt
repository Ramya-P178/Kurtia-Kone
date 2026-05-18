package com.example.kurtiak

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RequestsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_requests)

        val listView =
            findViewById<ListView>(R.id.listViewRequests)

        val requests = arrayOf(

            "Cotton - 1 Meter - Pending",
            "Silk - 0.5 Meter - Approved",
            "Denim - 2 Meter - Pending",
            "Wool - 1 Meter - Delivered"
        )

        val adapter = ArrayAdapter(

            this,
            android.R.layout.simple_list_item_1,
            requests
        )

        listView.adapter = adapter

        listView.setOnItemClickListener { _, _, position, _ ->

            Toast.makeText(

                this,
                "Selected: ${requests[position]}",
                Toast.LENGTH_SHORT

            ).show()
        }
    }
}