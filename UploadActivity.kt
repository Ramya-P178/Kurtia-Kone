package com.example.kurtiak

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class UploadActivity : AppCompatActivity() {

    private var imageUri: Uri? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_upload)

        val btnSelectImage = findViewById<Button>(R.id.btnSelectImage)
        val btnUpload = findViewById<Button>(R.id.btnUpload)

        val etSize = findViewById<EditText>(R.id.etSize)
        val etMaterial = findViewById<EditText>(R.id.etMaterial)
        val etLocation = findViewById<EditText>(R.id.etLocation)

        val imagePreview = findViewById<ImageView>(R.id.imagePreview)

        // Select image
        btnSelectImage.setOnClickListener {

            val intent = Intent()

            intent.type = "image/*"
            intent.action = Intent.ACTION_GET_CONTENT

            startActivityForResult(intent, 100)
        }

        // Upload button
        btnUpload.setOnClickListener {

            val size = etSize.text.toString()
            val material = etMaterial.text.toString()
            val location = etLocation.text.toString()

            if (imageUri == null) {

                Toast.makeText(this, "Please Select Image", Toast.LENGTH_SHORT).show()

            } else if (
                size.isEmpty() ||
                material.isEmpty() ||
                location.isEmpty()
            ) {

                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show()

            } else {

                Toast.makeText(this, "Upload Successful", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {

        super.onActivityResult(requestCode, resultCode, data)

        if (
            requestCode == 100 &&
            resultCode == RESULT_OK &&
            data != null
        ) {

            imageUri = data.data

            val imagePreview =
                findViewById<ImageView>(R.id.imagePreview)

            imagePreview.setImageURI(imageUri)
        }
    }
}